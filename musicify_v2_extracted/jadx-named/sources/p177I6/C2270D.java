package p177I6;

import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p028B6.C0251h;
import p1000zh.InterfaceC25929o;
import p133G3.C1491f;
import p136G6.EnumC1567f;
import p195J3.C2446B;
import p239L6.SharedPreferencesOnSharedPreferenceChangeListenerC3477a;
import p279N5.C3870Z;
import p494Xh.C7847c;

/* JADX INFO: renamed from: I6.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2270D extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: f */
    public Context f7293f;

    /* JADX INFO: renamed from: g */
    public SVMediaLibrary.SVMediaLibraryPtr f7294g;

    /* JADX INFO: renamed from: h */
    public C7847c f7295h;

    /* JADX INFO: renamed from: i */
    public C7847c f7296i;

    /* JADX INFO: renamed from: j */
    public C10503a.b f7297j;

    /* JADX INFO: renamed from: k */
    public String f7298k;

    /* JADX INFO: renamed from: v */
    public static void m3635v(File file) {
        if (!file.isDirectory() || file.listFiles() == null) {
            return;
        }
        for (File file2 : file.listFiles()) {
            if (file2.getName().startsWith("MediaLibrary")) {
                file2.toString();
                file2.delete();
            } else {
                file2.toString();
            }
        }
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: t */
    public final boolean mo3636t() {
        return true;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        Objects.toString(this.f7346c.state());
        MediaLibrary.MediaLibraryState mediaLibraryState = MediaLibrary.MediaLibraryState.IDLE;
        C10503a.b bVar = this.f7297j;
        bVar.m15143b(mediaLibraryState);
        bVar.m15142a(null);
        MediaErr.MediaError mediaErrorReset = this.f7294g.get().reset();
        SVMediaError sVMediaError = new SVMediaError(mediaErrorReset.errorCode());
        mediaErrorReset.deallocate();
        Context context = this.f7293f;
        SharedPreferencesOnSharedPreferenceChangeListenerC3477a sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d = SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(context);
        sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d.m5403b(new C0251h());
        sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d.f11758a.edit().putLong("cloud_revision", 0L).apply();
        String str = this.f7298k;
        if (str != null) {
            if (context.getResources().getBoolean(R.bool.enable_media_library_sdcard_path)) {
                File file = new File(C2446B.m3847a(C1491f.m2562c(context.getExternalFilesDir(null).getAbsolutePath()), File.separator, "Fuse"));
                if (file.exists()) {
                    m3635v(file);
                }
            } else {
                m3635v(new File(str));
            }
        }
        C19981l.m26525g(context, "context");
        C3870Z c3870zM5949f = C3870Z.m5949f(context);
        C19981l.m26524f(c3870zM5949f, "getInstance(...)");
        c3870zM5949f.m5951c("DeorphaningWorker");
        C3870Z c3870zM5949f2 = C3870Z.m5949f(context);
        C19981l.m26524f(c3870zM5949f2, "getInstance(...)");
        c3870zM5949f2.m5951c("RefreshMetadataWorker");
        C3870Z c3870zM5949f3 = C3870Z.m5949f(context);
        C19981l.m26524f(c3870zM5949f3, "getInstance(...)");
        c3870zM5949f3.m5951c("UpdateSubsPlaylistsWrk");
        if (sVMediaError.code() == SVMediaError.EnumC10513a.NoError) {
            EnumC1567f.INSTANCE.m2669e(context);
        }
        C7847c c7847c = this.f7295h;
        if (c7847c.m10291q()) {
            c7847c.mo1744c(mediaLibraryState);
        }
        c7847c.mo1743b();
        this.f7296i.mo1743b();
        InterfaceC0136b interfaceC0136b = this.f7347d;
        if (interfaceC0136b == null || !interfaceC0136b.mo318e()) {
            interfaceC25929o.onSuccess(sVMediaError);
        }
    }
}
