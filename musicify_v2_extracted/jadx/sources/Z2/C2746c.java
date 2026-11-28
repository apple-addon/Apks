package Z2;

import android.widget.RemoteViews;
import java.util.List;
import kotlin.Unit;
import p024b0.C3007h;
import p242la.C5328d;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: renamed from: Z2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2746c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27735d;

    public /* synthetic */ C2746c(int i10, int i11, Object obj, Object obj2) {
        this.f27732a = i11;
        this.f27734c = obj;
        this.f27735d = obj2;
        this.f27733b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f27732a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f27733b | 1);
                C2752f.b((RemoteViews) this.f27734c, (X2.s) this.f27735d, (InterfaceC6988n) obj, iM);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(this.f27733b | 1);
                C3007h.a((C7015c) this.f27734c, (List) this.f27735d, (InterfaceC6988n) obj, iM2);
                break;
            default:
                Integer num = (Integer) obj;
                num.getClass();
                List list = (List) obj2;
                kotlin.jvm.internal.l.g(list, "list");
                ((C5328d) this.f27734c).f63899h.k("TOP_SONGS", (String) this.f27735d, list, Integer.valueOf(this.f27733b), num);
                break;
        }
        return Unit.f62964a;
    }
}
