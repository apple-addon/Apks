package Sb;

import kotlin.Unit;
import p268mh.C5525w;
import p378s7.C6283b;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2175d1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f20105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f20106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f20108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f20109f;

    public /* synthetic */ C2175d1(O0.i iVar, Object obj, Object obj2, p308oi.a aVar, int i10, int i11) {
        this.f20104a = i11;
        this.f20105b = iVar;
        this.f20108e = obj;
        this.f20109f = obj2;
        this.f20106c = aVar;
        this.f20107d = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20104a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f20107d | 1);
                String str = (String) this.f20109f;
                p308oi.a aVar = this.f20106c;
                C2189f1.a(this.f20105b, (String) this.f20108e, str, aVar, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(this.f20107d | 1);
                C5525w c5525w = (C5525w) this.f20108e;
                C6283b c6283b = (C6283b) this.f20109f;
                p308oi.a aVar2 = this.f20106c;
                p378s7.u.d(this.f20105b, c5525w, c6283b, aVar2, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }
}
