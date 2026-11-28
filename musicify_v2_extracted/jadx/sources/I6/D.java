package I6;

import N5.Z;
import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import java.io.File;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f7219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Xh.c f7221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Xh.c f7222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.medialibrary.library.a.b f7223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f7224k;

    public static void v(File file) {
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

    @Override // I6.V
    public final boolean t() {
        return true;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        Objects.toString(this.f7271c.state());
        MediaLibrary.MediaLibraryState mediaLibraryState = MediaLibrary.MediaLibraryState.IDLE;
        com.apple.android.medialibrary.library.a.b bVar = this.f7223j;
        bVar.b(mediaLibraryState);
        bVar.a(null);
        MediaErr.MediaError mediaErrorReset = this.f7220g.get().reset();
        SVMediaError sVMediaError = new SVMediaError(mediaErrorReset.errorCode());
        mediaErrorReset.deallocate();
        Context context = this.f7219f;
        L6.a aVarD = L6.a.d(context);
        aVarD.b(new B6.h());
        aVarD.f11624a.edit().putLong("cloud_revision", 0L).apply();
        String str = this.f7224k;
        if (str != null) {
            if (context.getResources().getBoolean(R.bool.enable_media_library_sdcard_path)) {
                File file = new File(J3.B.a(G3.f.c(context.getExternalFilesDir(null).getAbsolutePath()), File.separator, "Fuse"));
                if (file.exists()) {
                    v(file);
                }
            } else {
                v(new File(str));
            }
        }
        kotlin.jvm.internal.l.g(context, "context");
        Z zF = Z.f(context);
        kotlin.jvm.internal.l.f(zF, "getInstance(...)");
        zF.c("DeorphaningWorker");
        Z zF2 = Z.f(context);
        kotlin.jvm.internal.l.f(zF2, "getInstance(...)");
        zF2.c("RefreshMetadataWorker");
        Z zF3 = Z.f(context);
        kotlin.jvm.internal.l.f(zF3, "getInstance(...)");
        zF3.c("UpdateSubsPlaylistsWrk");
        if (sVMediaError.code() == SVMediaError.a.NoError) {
            G6.f.INSTANCE.e(context);
        }
        Xh.c cVar = this.f7221h;
        if (cVar.q()) {
            cVar.c(mediaLibraryState);
        }
        cVar.b();
        this.f7222i.b();
        Ah.b bVar2 = this.f7272d;
        if (bVar2 == null || !bVar2.e()) {
            oVar.onSuccess(sVMediaError);
        }
    }
}
