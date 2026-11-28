package X6;

import Gj.C1149a;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.profiles.d0;
import com.apple.android.music.profiles.e0;
import java.util.ArrayList;
import kotlin.Unit;
import p268mh.C5525w;
import p308oi.l;
import p308oi.p;
import p435v7.F;
import p435v7.r;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25878e;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, int i10, int i11) {
        this.f25874a = i11;
        this.f25875b = obj;
        this.f25876c = obj2;
        this.f25877d = obj3;
        this.f25878e = obj4;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25874a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(1);
                String str = (String) this.f25875b;
                ArrayList arrayList = (ArrayList) this.f25877d;
                l lVar = (l) this.f25878e;
                C1149a.c(str, (String) this.f25876c, arrayList, lVar, (InterfaceC6988n) obj, iM);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM2 = o.m(1);
                C7015c c7015c = (C7015c) this.f25877d;
                p308oi.a aVar = (p308oi.a) this.f25878e;
                e0.a((O0.i.a) this.f25875b, (d0) this.f25876c, c7015c, aVar, (InterfaceC6988n) obj, iM2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM3 = o.m(385);
                F f10 = (F) this.f25875b;
                C5525w c5525w = (C5525w) this.f25878e;
                r.a(f10, (C3348b) this.f25876c, (B7.c) this.f25877d, c5525w, (InterfaceC6988n) obj, iM3);
                break;
        }
        return Unit.f62964a;
    }
}
