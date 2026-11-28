package Sb;

import com.apple.android.music.R;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import kotlin.Unit;
import p506z0.InterfaceC6996r0;

/* JADX INFO: renamed from: Sb.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2223k0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20272b;

    public /* synthetic */ C2223k0(Object obj, int i10) {
        this.f20271a = i10;
        this.f20272b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f20272b;
        switch (this.f20271a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.F(((S0) obj2).f19784k.d().floatValue());
                return Unit.f62964a;
            case 1:
                return Float.valueOf(((Float) obj).floatValue() * ((C2248n4) obj2).f20338b);
            case 2:
                O1.c offset = (O1.c) obj;
                kotlin.jvm.internal.l.g(offset, "$this$offset");
                return new O1.j((((long) p347qi.a.b(((Wb.A) obj2).f24848e.a())) << 32) | (((long) 0) & 4294967295L));
            case 3:
                ((InterfaceC6996r0) obj2).f(((Integer) obj).intValue());
                return Unit.f62964a;
            case 4:
                return ((Integer[]) obj2)[((Integer) obj).intValue()];
            case 5:
                String id2 = (String) obj;
                kotlin.jvm.internal.l.g(id2, "id");
                int i10 = SocialProfileRoomFragment.f50080c;
                M9.p.p(E1.M.g((SocialProfileRoomFragment) obj2), R.id.action_social_profile, F9.g.d("key_profile_id", id2), null, null, 12);
                return Unit.f62964a;
            case 6:
                m1.y0.a layout = (m1.y0.a) obj;
                kotlin.jvm.internal.l.g(layout, "$this$layout");
                layout.h((p252m1.y0) obj2, 0, 0, 0.0f);
                return Unit.f62964a;
            case 7:
                return Boolean.valueOf(kotlin.jvm.internal.l.c(((p331q0.T) obj).f69023a, (p331q0.E0) obj2));
            default:
                Integer num = (Integer) obj;
                num.intValue();
                ((p337q7.k) obj2).f69517h.invoke(num);
                return Unit.f62964a;
        }
    }
}
