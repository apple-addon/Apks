package S;

import T0.InterfaceC2347o;
import android.view.View;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.model.Link;
import java.util.List;
import kotlin.Unit;
import p268mh.C5510g;
import p268mh.C5514k;
import p268mh.C5523u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18859c;

    public /* synthetic */ u1(Object obj, int i10, Object obj2) {
        this.f18857a = i10;
        this.f18858b = obj;
        this.f18859c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f18857a) {
            case 0:
                w1 w1Var = (w1) this.f18858b;
                View view = (View) this.f18859c;
                w1Var.a(view);
                return new v1(w1Var, view);
            case 1:
                Link selectedGenre = (Link) obj;
                kotlin.jvm.internal.l.g(selectedGenre, "selectedGenre");
                ((p308oi.l) this.f18858b).invoke(selectedGenre);
                ((p308oi.a) this.f18859c).invoke();
                return Unit.f62964a;
            case 2:
                return EmojiGroupDao_Impl.insert$lambda$1((EmojiGroupDao_Impl) this.f18858b, (List) this.f18859c, (p295o5.a) obj);
            case 3:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                com.apple.android.music.metrics.c.h((N8.q) this.f18858b, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "Search", null, null, null, null, null, null, 1008);
                ((InterfaceC2347o) this.f18859c).x(false);
                return Unit.f62964a;
            default:
                C5510g area = (C5510g) obj;
                kotlin.jvm.internal.l.g(area, "area");
                ((C5514k) this.f18858b).getClass();
                C5523u c5523u = (C5523u) this.f18859c;
                return Boolean.valueOf(c5523u == null || area.f65556c.a() < c5523u.f65603M);
        }
    }
}
