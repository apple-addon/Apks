package J4;

import I3.C1300v;
import android.os.BadParcelableException;
import android.os.Bundle;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.search.fragments.viewpager.C4063b;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f8234c;

    public /* synthetic */ Q1(Object obj, Serializable serializable, int i10) {
        this.f8232a = i10;
        this.f8233b = obj;
        this.f8234c = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11;
        Serializable serializable = this.f8234c;
        Object obj = this.f8233b;
        switch (this.f8232a) {
            case 0:
                R1.a aVar = (R1.a) obj;
                aVar.getClass();
                int i12 = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) serializable;
                    if (i12 < arrayList.size()) {
                        R1.b bVar = (R1.b) arrayList.get(i12);
                        Bundle bundle = bVar.f8251d;
                        K4.i iVar = bVar.f8252e;
                        R1 r10 = R1.this;
                        if (bundle != null) {
                            try {
                                bundle.setClassLoader(r10.f8243x.f8082f.getClassLoader());
                                i10 = bundle.getInt("android.media.browse.extra.PAGE", -1);
                                i11 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                            } catch (BadParcelableException unused) {
                                iVar.f(null);
                                return;
                            }
                        } else {
                            i10 = 0;
                            i11 = Integer.MAX_VALUE;
                        }
                        int i13 = (i10 < 0 || i11 < 1) ? Integer.MAX_VALUE : i11;
                        A1.a aVarH = C1463t.h(r10.f8243x.f8082f, bundle);
                        C1452q2.e eVar = bVar.f8248a;
                        C1377b2 c1377b2 = r10.f8243x;
                        Zf.q qVarL = c1377b2.f8440H.l(c1377b2.f8439G, c1377b2.z(eVar), bVar.f8250c, i13, aVarH);
                        qVarL.o(new RunnableC1372a2(c1377b2, qVarL, eVar, i13), new U1(c1377b2));
                        Zf.v vVarD0 = C3.d0.d0(qVarL, new C1300v(r10, 2));
                        vVarD0.o(new P1(vVarD0, 0, iVar), Zf.h.INSTANCE);
                        i12++;
                        break;
                    }
                    break;
                }
                break;
            default:
                int i14 = C4063b.f48984n0;
                com.apple.android.music.metrics.b.J(((C4063b) obj).getContext(), "Search", (String) serializable, SearchEvent.ActionType.input, 0, null, "keyboard");
                break;
        }
    }
}
