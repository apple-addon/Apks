package p221k8;

import H0.h;
import N8.q;
import S.t1;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Set;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p331q0.C5797z0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62035a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f62036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f62037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f62038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f62039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f62040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f62041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f62042h;

    public /* synthetic */ K0(int i10, h hVar, h hVar2, h hVar3, h hVar4, t1 t1Var, h hVar5, int i11) {
        this.f62036b = i10;
        this.f62037c = hVar;
        this.f62038d = hVar2;
        this.f62039e = hVar3;
        this.f62040f = hVar4;
        this.f62041g = t1Var;
        this.f62042h = hVar5;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f62035a) {
            case 0:
                ((Integer) obj2).intValue();
                M0.b((q) this.f62037c, (Set) this.f62038d, (MediaEntity[]) this.f62039e, (l) this.f62040f, (a) this.f62041g, (a) this.f62042h, (InterfaceC6988n) obj, o.m(this.f62036b | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iM = o.m(24577);
                h hVar = (h) this.f62038d;
                h hVar2 = (h) this.f62039e;
                h hVar3 = (h) this.f62040f;
                t1 t1Var = (t1) this.f62041g;
                h hVar4 = (h) this.f62042h;
                C5797z0.c(this.f62036b, (h) this.f62037c, hVar, hVar2, hVar3, t1Var, hVar4, (InterfaceC6988n) obj, iM);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ K0(q qVar, Set set, MediaEntity[] mediaEntityArr, l lVar, a aVar, a aVar2, int i10) {
        this.f62037c = qVar;
        this.f62038d = set;
        this.f62039e = mediaEntityArr;
        this.f62040f = lVar;
        this.f62041g = aVar;
        this.f62042h = aVar2;
        this.f62036b = i10;
    }
}
