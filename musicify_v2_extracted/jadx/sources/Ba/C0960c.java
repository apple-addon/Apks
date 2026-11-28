package Ba;

import S.R0;
import kotlin.Unit;
import p242la.C5376t0;
import p268mh.C5525w;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Ba.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0960c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f1083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1087f;

    public /* synthetic */ C0960c(Object obj, Object obj2, Object obj3, p308oi.a aVar, int i10, int i11) {
        this.f1082a = i11;
        this.f1085d = obj;
        this.f1086e = obj2;
        this.f1087f = obj3;
        this.f1083b = aVar;
        this.f1084c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1082a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f1084c | 1);
                R0 r10 = (R0) this.f1087f;
                p308oi.a aVar = this.f1083b;
                ((C) this.f1085d).g((O0.i) this.f1086e, r10, aVar, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(this.f1084c | 1);
                C5525w c5525w = (C5525w) this.f1087f;
                p308oi.a aVar2 = this.f1083b;
                C5376t0.c((O0.i.a) this.f1085d, (String) this.f1086e, c5525w, aVar2, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }
}
