package J3;

import C3.C1004w;
import K3.InterfaceC1605h;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.Predicate;
import p506z0.C6994q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements C1004w.a, Dh.e, Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7862a;

    public /* synthetic */ A(int i10) {
        this.f7862a = i10;
    }

    public static p020ai.n a(int i10, C6994q c6994q, boolean z10) {
        c6994q.P(i10);
        c6994q.Y(z10);
        return new p020ai.n();
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f7862a) {
            case 3:
                int i10 = AbstractC3407a.f40723k;
                break;
            default:
                LibraryPrimaryViewModel.lambda$refreshHeaders$4((Throwable) obj);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return HttpDataSource.lambda$static$0((String) obj);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        switch (this.f7862a) {
            case 0:
                ((InterfaceC1328b) obj).getClass();
                break;
            case 1:
                ((z3.F.c) obj).onPlaybackStateChanged(1);
                break;
            default:
                ((InterfaceC1605h.a) obj).onReleased();
                break;
        }
    }

    public /* synthetic */ A(InterfaceC1328b.a aVar, p509z3.y yVar) {
        this.f7862a = 0;
    }
}
