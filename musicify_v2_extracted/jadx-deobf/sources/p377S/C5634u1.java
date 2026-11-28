package p377S;

import android.view.View;
import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.model.Link;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20688g;
import mh.C20692k;
import mh.C20702u;
import p282N8.InterfaceC3945q;
import p398T0.InterfaceC6251o;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5634u1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19098a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19099b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19100c;

    public /* synthetic */ C5634u1(Object obj, int i10, Object obj2) {
        this.f19098a = i10;
        this.f19099b = obj;
        this.f19100c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19098a) {
            case 0:
                C5640w1 c5640w1 = (C5640w1) this.f19099b;
                View view = (View) this.f19100c;
                c5640w1.m8239a(view);
                return new C5637v1(c5640w1, view);
            case 1:
                Link selectedGenre = (Link) obj;
                C19981l.m26525g(selectedGenre, "selectedGenre");
                ((InterfaceC21233l) this.f19099b).invoke(selectedGenre);
                ((InterfaceC21222a) this.f19100c).invoke();
                return Unit.f64582a;
            case 2:
                return EmojiGroupDao_Impl.insert$lambda$1((EmojiGroupDao_Impl) this.f19099b, (List) this.f19100c, (InterfaceC21050a) obj);
            case 3:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                C13332c.m16937h((InterfaceC3945q) this.f19099b, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "Search", null, null, null, null, null, null, 1008);
                ((InterfaceC6251o) this.f19100c).mo8556x(false);
                return Unit.f64582a;
            default:
                C20688g area = (C20688g) obj;
                C19981l.m26525g(area, "area");
                ((C20692k) this.f19099b).getClass();
                C20702u c20702u = (C20702u) this.f19100c;
                return Boolean.valueOf(c20702u == null || area.f67212c.mo31756a() < c20702u.f67259M);
        }
    }
}
