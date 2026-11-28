package Wb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p493y7.O;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f24903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f24906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f24907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f24908g;

    public /* synthetic */ i(O0.i iVar, Object obj, Object obj2, Object obj3, Object obj4, int i10, int i11) {
        this.f24902a = i11;
        this.f24903b = iVar;
        this.f24905d = obj;
        this.f24906e = obj2;
        this.f24907f = obj3;
        this.f24908g = obj4;
        this.f24904c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24902a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f24904c | 1);
                A a10 = (A) this.f24907f;
                p308oi.l lVar = (p308oi.l) this.f24908g;
                r.c(this.f24903b, (List) this.f24905d, (List) this.f24906e, a10, lVar, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(this.f24904c | 1);
                String str = (String) this.f24907f;
                String str2 = (String) this.f24908g;
                O.a(this.f24903b, (MediaEntity) this.f24905d, (p337q7.j) this.f24906e, str, str2, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }
}
