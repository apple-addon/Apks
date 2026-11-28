package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p118F9.C1361g;
import p262M9.C3671p;
import p295O1.C4296j;
import p295O1.InterfaceC4289c;
import p438V0.InterfaceC6967M;
import p469Wb.C7435A;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;
import p822q0.C21766T;
import p822q0.InterfaceC21738E0;
import p828q7.C21867k;
import p837qi.C22829a;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: Sb.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6081k0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20532a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20533b;

    public /* synthetic */ C6081k0(Object obj, int i10) {
        this.f20532a = i10;
        this.f20533b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f20533b;
        switch (this.f20532a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9340F(((C5948S0) obj2).f20039k.m3481d().floatValue());
                return Unit.f64582a;
            case 1:
                return Float.valueOf(((Float) obj).floatValue() * ((C6106n4) obj2).f20599b);
            case 2:
                InterfaceC4289c offset = (InterfaceC4289c) obj;
                C19981l.m26525g(offset, "$this$offset");
                return new C4296j((((long) C22829a.m29134b(((C7435A) obj2).f25182e.mo31756a())) << 32) | (((long) 0) & 4294967295L));
            case 3:
                ((InterfaceC25617r0) obj2).mo31949f(((Integer) obj).intValue());
                return Unit.f64582a;
            case 4:
                return ((Integer[]) obj2)[((Integer) obj).intValue()];
            case 5:
                String id2 = (String) obj;
                C19981l.m26525g(id2, "id");
                int i10 = SocialProfileRoomFragment.f51451c;
                C3671p.m5699p(C0953M.m1666g((SocialProfileRoomFragment) obj2), R.id.action_social_profile, C1361g.m2291d("key_profile_id", id2), null, null, 12);
                return Unit.f64582a;
            case 6:
                AbstractC20556y0.a layout = (AbstractC20556y0.a) obj;
                C19981l.m26525g(layout, "$this$layout");
                layout.m27094h((AbstractC20556y0) obj2, 0, 0, 0.0f);
                return Unit.f64582a;
            case 7:
                return Boolean.valueOf(C19981l.m26521c(((C21766T) obj).f70720a, (InterfaceC21738E0) obj2));
            default:
                Integer num = (Integer) obj;
                num.intValue();
                ((C21867k) obj2).f71225h.invoke(num);
                return Unit.f64582a;
        }
    }
}
