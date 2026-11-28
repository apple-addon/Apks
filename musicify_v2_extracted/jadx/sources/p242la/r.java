package p242la;

import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.replayinapp.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p268mh.C5525w;
import p308oi.a;
import p308oi.p;
import p421uc.G;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f64141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f64142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f64143d;

    public /* synthetic */ r(int i10, int i11, Object obj, Object obj2) {
        this.f64140a = i11;
        this.f64142c = obj;
        this.f64143d = obj2;
        this.f64141b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f64140a) {
            case 0:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                List list = (List) obj2;
                l.g(list, "list");
                ((C5328d) this.f64142c).f63900i.invoke(Integer.valueOf(this.f64141b), (Relationship) this.f64143d, list.get(iIntValue), num);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int iM = o.m(this.f64141b | 1);
                C5365p0.b((C5525w) this.f64142c, (C5325c) this.f64143d, (InterfaceC6988n) obj, iM);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iM2 = o.m(7);
                String str = (String) this.f64143d;
                int i10 = this.f64141b;
                G.e((ArrayList) this.f64142c, str, (InterfaceC6988n) obj, iM2, i10);
                break;
            default:
                ((Integer) obj2).intValue();
                int iM3 = o.m(this.f64141b | 1);
                e.b((MediaEntity) this.f64142c, (a) this.f64143d, (InterfaceC6988n) obj, iM3);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ r(ArrayList arrayList, String str, int i10, int i11) {
        this.f64140a = 2;
        this.f64142c = arrayList;
        this.f64143d = str;
        this.f64141b = i11;
    }

    public /* synthetic */ r(C5328d c5328d, int i10, Relationship relationship) {
        this.f64140a = 0;
        this.f64142c = c5328d;
        this.f64141b = i10;
        this.f64143d = relationship;
    }
}
