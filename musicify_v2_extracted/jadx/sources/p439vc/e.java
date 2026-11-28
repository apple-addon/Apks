package p439vc;

import C4.f;
import Qb.a;
import X2.j;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.x;
import p144gc.d;
import p263mc.I;
import p263mc.O;
import p308oi.p;
import p474x9.a2;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f77613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f77614b;

    public e(Context context, MediaEntity mediaEntity) {
        this.f77613a = mediaEntity;
        this.f77614b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        Iterable iterableJ;
        String title;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            q.f77654c.getClass();
            O2.e.a<String> aVar = q.f77655d;
            interfaceC6988n2.z(1333953144);
            interfaceC6988n2.z(-534706435);
            Object objY = interfaceC6988n2.y(j.f25518c);
            if (objY == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences");
            }
            interfaceC6988n2.N();
            Object objC = ((O2.e) objY).c(aVar);
            interfaceC6988n2.N();
            MediaEntity mediaEntityA = a2.a((String) objC);
            if (mediaEntityA == null) {
                mediaEntityA = this.f77613a;
            }
            String string = null;
            Recommendation recommendation = mediaEntityA instanceof Recommendation ? (Recommendation) mediaEntityA : null;
            if (recommendation == null || (iterableJ = q.j(recommendation)) == null) {
                iterableJ = x.f36258a;
            }
            O.f65263a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = f.c(O.f65273k, interfaceC6988n2);
            Iterable<I> iterable = iterableJ;
            boolean z10 = false;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (((I) it.next()).f65237a.equals(((O.d) interfaceC7000t0C.getValue()).f65286c)) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (recommendation == null || (title = recommendation.getTitle()) == null) {
                title = "";
            }
            if (recommendation != null) {
                interfaceC6988n2.P(-1895383093);
                ArrayList arrayList = new ArrayList(p042bi.p.A(iterable, 10));
                for (I i10 : iterable) {
                    arrayList.add(new I(i10.f65237a, i10.f65238b, i10.f65239c, i10.f65240d, i10.f65237a.equals(((O.d) interfaceC7000t0C.getValue()).f65286c), i10.f65242f, i10.f65243g, i10.f65244h, i10.f65245i));
                }
                k.b(z10, title, arrayList, null, interfaceC6988n2, 0, 8);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1895034188);
                d.d().getClass();
                Context context = this.f77614b;
                boolean zF = d.f(context);
                O.f65263a.getClass();
                a.f15781a.getClass();
                boolean zH = a.h();
                if (!zF) {
                    string = context.getString(R.string.appwidget_state_offline);
                } else if (!zH) {
                    string = context.getString(R.string.appwidget_state_no_subscription);
                }
                String string2 = context.getString(R.string.appwidget_name_recommendations);
                l.f(string2, "getString(...)");
                k.b(z10, string2, null, string, interfaceC6988n2, BR.showDescription, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
