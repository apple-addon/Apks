package p116F7;

import android.app.RemoteAction;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0809o;
import p073D7.InterfaceC0815u;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: F7.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1336s implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4030a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4031b;

    public /* synthetic */ C1336s(Object obj, int i10) {
        this.f4030a = i10;
        this.f4031b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0065  */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        boolean z10;
        Object obj3 = this.f4031b;
        switch (this.f4030a) {
            case 0:
                InterfaceC0815u.a state = (InterfaceC0815u.a) obj2;
                C19981l.m26525g((String) obj, "<unused var>");
                C19981l.m26525g(state, "state");
                if (((C1341x) obj3).f4040b.hasNetworkConnection()) {
                    z10 = false;
                } else {
                    InterfaceC0809o.f2723a.getClass();
                    if (C19981l.m26521c(state.f2748a, InterfaceC0809o.b.f2730f)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                return InterfaceC0815u.a.m1461a(state, null, null, false, false, false, z10, 31);
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                C19981l.m26525g(entities, "entities");
                int i10 = SocialProfileFragment.f51437g;
                ((SocialProfileFragment) obj3).onLockupLongClicked(iIntValue, entities, null);
                return Unit.f64582a;
            default:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                ((Integer) obj2).getClass();
                interfaceC25604n.mo31810P(-1376593684);
                String string = ((RemoteAction) obj3).getTitle().toString();
                interfaceC25604n.mo31804J();
                return string;
        }
    }
}
