package p057cb;

import O0.i;
import com.apple.android.music.library3.librarypin.o;
import java.util.List;
import kotlin.Unit;
import p308oi.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: cb.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3179o0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37098a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37102e;

    public /* synthetic */ C3179o0(int i10, i.a aVar, String str, String str2, List list) {
        this.f37099b = str;
        this.f37101d = list;
        this.f37102e = aVar;
        this.f37100c = str2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37098a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(1);
                a aVar = (a) this.f37101d;
                a aVar2 = (a) this.f37102e;
                C3181p0.b(this.f37099b, this.f37100c, aVar, aVar2, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = o.m(1);
                String str = this.f37099b;
                p383sc.p.a(iM2, (i.a) this.f37102e, str, this.f37100c, (List) this.f37101d, (InterfaceC6988n) obj);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3179o0(String str, String str2, a aVar, a aVar2, int i10) {
        this.f37099b = str;
        this.f37100c = str2;
        this.f37101d = aVar;
        this.f37102e = aVar2;
    }
}
