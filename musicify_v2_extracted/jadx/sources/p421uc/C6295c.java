package p421uc;

import O2.e;
import Qb.a;
import X2.j;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p263mc.O;
import p308oi.p;
import p474x9.a2;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: uc.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6295c implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f76590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f76591b;

    public C6295c(Context context, List list) {
        this.f76590a = list;
        this.f76591b = context;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            J j10 = J.f76574c;
            j10.getClass();
            e.a<String> aVar = J.f76576e;
            interfaceC6988n2.z(1333953144);
            interfaceC6988n2.z(-534706435);
            Object objY = interfaceC6988n2.y(j.f25518c);
            if (objY == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences");
            }
            interfaceC6988n2.N();
            Object objC = ((e) objY).c(aVar);
            interfaceC6988n2.N();
            List<MediaEntity> listC = a2.c((String) objC);
            if (listC == null) {
                listC = this.f76590a;
            } else {
                if (listC.isEmpty()) {
                    listC = null;
                }
                if (listC == null) {
                    listC = this.f76590a;
                }
            }
            ArrayList arrayListJ = listC != null ? j10.j(listC) : null;
            if (arrayListJ == null || arrayListJ.isEmpty()) {
                interfaceC6988n2.P(1471145704);
                O.f65263a.getClass();
                a.f15781a.getClass();
                boolean zH = a.h();
                Context context = this.f76591b;
                G.e(arrayListJ, !zH ? context.getString(R.string.appwidget_state_no_subscription) : context.getString(R.string.appwidget_state_no_recently_played), interfaceC6988n2, 6, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(1470963269);
                G.e(arrayListJ, null, interfaceC6988n2, 6, 4);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
