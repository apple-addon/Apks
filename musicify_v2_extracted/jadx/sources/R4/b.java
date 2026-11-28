package R4;

import E1.L;
import I.Y0;
import com.apple.android.music.applecurator.AppleCuratorViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16848a;

    public /* synthetic */ b(int i10) {
        this.f16848a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f16848a) {
            case 0:
                p374s3.c cVar = new p374s3.c();
                cVar.a(G.f62970a.b(c.a.class), new Y0(2));
                return cVar.b();
            case 1:
                return Unit.f62964a;
            case 2:
                return AppleCuratorViewModel.epoxyBundle_delegate$lambda$0();
            case 3:
                com.apple.android.music.browse.m mVar = com.apple.android.music.browse.m.f38382a;
                com.apple.android.music.browse.m.f38383b.setValue(Boolean.TRUE);
                return Unit.f62964a;
            case 4:
                sb.d.b impl = p382sb.d.f75574a;
                kotlin.jvm.internal.l.g(impl, "impl");
                if (impl == sb.d.b.AndroidAsync) {
                    return new p382sb.e();
                }
                return impl == sb.d.b.Ktor ? new p382sb.f() : new p382sb.g();
            default:
                return C4.f.h(new L(7, 0L, (String) null));
        }
    }
}
