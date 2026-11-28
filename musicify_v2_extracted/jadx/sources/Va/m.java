package Va;

import Ta.C2390o;
import Ta.k0;
import V0.C2548n;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import p446w0.F0;
import p446w0.U0;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23614a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f23615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f23616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f23618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f23619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f23620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f23621h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f23622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f23623k;

    public /* synthetic */ m(O0.i iVar, H0.h hVar, H0.h hVar2, H0.h hVar3, F0 f10, X x10, float f11, H0.h hVar4, int i10) {
        this.f23617d = iVar;
        this.f23618e = hVar;
        this.f23619f = hVar2;
        this.f23620g = hVar3;
        this.f23621h = f10;
        this.f23622j = x10;
        this.f23615b = f11;
        this.f23623k = hVar4;
        this.f23616c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f23614a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f23616c | 1);
                Pair pair = (Pair) this.f23617d;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f23619f;
                C2390o c2390o = (C2390o) this.f23620g;
                k0 k0Var = (k0) this.f23621h;
                Pair pair2 = (Pair) this.f23618e;
                C2548n c2548n = (C2548n) this.f23622j;
                C2548n c2548n2 = (C2548n) this.f23623k;
                u.a(pair, linkedHashMap, c2390o, k0Var, pair2, this.f23615b, c2548n, c2548n2, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(this.f23616c | 1);
                F0 f10 = (F0) this.f23621h;
                H0.h hVar = (H0.h) this.f23623k;
                U0.a((O0.i) this.f23617d, (H0.h) this.f23618e, (H0.h) this.f23619f, (H0.h) this.f23620g, f10, (X) this.f23622j, this.f23615b, hVar, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ m(Pair pair, LinkedHashMap linkedHashMap, C2390o c2390o, k0 k0Var, Pair pair2, float f10, C2548n c2548n, C2548n c2548n2, int i10) {
        this.f23617d = pair;
        this.f23619f = linkedHashMap;
        this.f23620g = c2390o;
        this.f23621h = k0Var;
        this.f23618e = pair2;
        this.f23615b = f10;
        this.f23622j = c2548n;
        this.f23623k = c2548n2;
        this.f23616c = i10;
    }
}
