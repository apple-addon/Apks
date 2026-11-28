package p177I6;

import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;
import p494Xh.C7847c;

/* JADX INFO: renamed from: I6.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2283Q extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f7332l = 0;

    /* JADX INFO: renamed from: f */
    public Context f7333f;

    /* JADX INFO: renamed from: g */
    public SVMediaLibrary.SVMediaLibraryPtr f7334g;

    /* JADX INFO: renamed from: h */
    public MediaLibrary.EnumC10502g f7335h;

    /* JADX INFO: renamed from: i */
    public C7847c f7336i;

    /* JADX INFO: renamed from: j */
    public UpdateLibraryOperationCallback f7337j;

    /* JADX INFO: renamed from: k */
    public UpdateProgressEventCallback f7338k;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        this.f7337j = new UpdateLibraryOperationCallback(new C2281O(this, interfaceC25929o));
        this.f7338k = new UpdateProgressEventCallback(new C2282P());
        this.f7334g.get().updateLibrary(this.f7335h.m15111a(), this.f7337j, this.f7338k).deallocate();
        this.f7337j.deallocate();
    }
}
