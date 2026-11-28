package p033b9;

import O0.i;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p456wa.C6703v;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: b9.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3107v implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35567a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35571e;

    public /* synthetic */ C3107v(i iVar, String str, String str2, String str3, int i10) {
        this.f35570d = iVar;
        this.f35568b = str;
        this.f35569c = str2;
        this.f35571e = str3;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f35567a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(1);
                String str = this.f35569c;
                l lVar = (l) this.f35570d;
                a aVar = (a) this.f35571e;
                C3108w.a(this.f35568b, str, lVar, aVar, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = o.m(1);
                String str2 = this.f35569c;
                String str3 = (String) this.f35571e;
                C6703v.e((i) this.f35570d, this.f35568b, str2, str3, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3107v(String str, String str2, l lVar, a aVar, int i10) {
        this.f35568b = str;
        this.f35569c = str2;
        this.f35570d = lVar;
        this.f35571e = aVar;
    }
}
