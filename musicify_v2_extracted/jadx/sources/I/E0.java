package I;

import V0.AbstractC2555v;
import V0.C2558y;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.C3884b;
import com.apple.android.music.player.C3979z0;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.stores.AccountStore;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p447w1.C6552g;
import p447w1.C6561p;
import p506z0.InterfaceC6996r0;
import p507z1.AbstractC7027o;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6601b;

    public /* synthetic */ E0(Object obj, int i10) {
        this.f6600a = i10;
        this.f6601b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0122  */
    /* JADX WARN: Code duplicated, block: B:50:0x0126  */
    /* JADX WARN: Code duplicated, block: B:52:0x0129  */
    /* JADX WARN: Code duplicated, block: B:55:0x012e  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        C3884b c3884b;
        C3979z0 c3979z0;
        p507z1.Q q2 = null;
        Object obj2 = this.f6601b;
        switch (this.f6600a) {
            case 0:
                return new O0((C0) obj2);
            case 1:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                return new Ua.I((Map) obj2);
            case 2:
                p088dk.a buildSerialDescriptor = (p088dk.a) obj;
                kotlin.jvm.internal.l.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                buildSerialDescriptor.a("type", fk.o0.f58341b, (12 & 8) == 0);
                StringBuilder sb2 = new StringBuilder("kotlinx.serialization.Polymorphic<");
                p044bk.f fVar = (p044bk.f) obj2;
                sb2.append(fVar.f36347a.i());
                sb2.append('>');
                buildSerialDescriptor.a("value", p088dk.h.c(sb2.toString(), dk.i.a.f56974a, new p088dk.e[0], new Vb.N(4)), (12 & 8) == 0);
                List<? extends Annotation> list = fVar.f36348b;
                kotlin.jvm.internal.l.g(list, "<set-?>");
                buildSerialDescriptor.f56941b = list;
                return Unit.f62964a;
            case 3:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                drawWithContent.Z1();
                X0.e.J1(drawWithContent, (AbstractC2555v) obj2, 0L, 0L, 0.0f, null, null, 6, 62);
                return Unit.f62964a;
            case 4:
                CustomTextView.c cVar = CustomTextView.f42238T;
                ((CustomTextView) obj2).i();
                return Unit.f62964a;
            case 5:
                MediaEntity itemToRemove = (MediaEntity) obj;
                int i10 = LibraryPinsFragment.f43875Q;
                kotlin.jvm.internal.l.g(itemToRemove, "itemToRemove");
                ((LibraryPinsFragment) obj2).A1(itemToRemove);
                return Unit.f62964a;
            case 6:
                List<p121fa.a> list2 = (List) obj;
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) obj2;
                C3884b c3884b2 = newPlayerQueueViewFragment.f46502u0;
                if (c3884b2 == null) {
                    kotlin.jvm.internal.l.m("itemTouchHelper");
                    throw null;
                }
                C3979z0 c3979z1 = c3884b2.f46336C;
                if (c3979z1 != null) {
                    kotlin.jvm.internal.l.e(c3979z1, "null cannot be cast to non-null type com.apple.android.music.player.NewUpNextTouchCallback");
                    if (c3979z1.l) {
                        c3884b = newPlayerQueueViewFragment.f46502u0;
                        if (c3884b != null) {
                            kotlin.jvm.internal.l.m("itemTouchHelper");
                            throw null;
                        }
                        C3979z0 c3979z2 = c3884b.f46336C;
                        c3979z0 = c3979z2 != null ? c3979z2 : null;
                        if (c3979z0 != null) {
                            c3979z0.f47174H = true;
                        }
                    } else {
                        p100ea.a aVar = newPlayerQueueViewFragment.f46501t0;
                        if (aVar == null) {
                            kotlin.jvm.internal.l.m("adapter");
                            throw null;
                        }
                        aVar.x(list2);
                    }
                } else {
                    c3884b = newPlayerQueueViewFragment.f46502u0;
                    if (c3884b != null) {
                        kotlin.jvm.internal.l.m("itemTouchHelper");
                        throw null;
                    }
                    C3979z0 c3979z3 = c3884b.f46336C;
                    if (c3979z3 != null) {
                    }
                    if (c3979z0 != null) {
                        c3979z0.f47174H = true;
                    }
                }
                return Unit.f62964a;
            case 7:
                return Boolean.valueOf(AccountStore.addAccount$lambda$8$lambda$6((Account) obj2, (Account) obj));
            case 8:
                ((InterfaceC6996r0) obj2).f((int) (((O1.l) obj).f14406a & 4294967295L));
                return Unit.f62964a;
            case 9:
                List list3 = (List) obj;
                p290o0.o oVar = (p290o0.o) obj2;
                p507z1.Q q10 = oVar.s2().f66335n;
                if (q10 != null) {
                    p507z1.P p8 = q10.f86313a;
                    p507z1.X x10 = oVar.f66400M;
                    V0.C c10 = oVar.f66410b0;
                    q2 = new p507z1.Q(new p507z1.P(p8.f86303a, p507z1.X.e(x10, c10 != null ? c10.a() : C2558y.f23311i, 0L, null, null, null, 0L, null, 0, 0L, 16777214), p8.f86305c, p8.f86306d, p8.f86307e, p8.f86308f, p8.f86309g, p8.f86310h, p8.f86311i, p8.f86312j), q10.f86314b, q10.f86315c);
                    list3.add(q2);
                }
                return Boolean.valueOf(q2 != null);
            case 10:
                p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
                p447w1.K<List<C6552g>> k10 = C6561p.f80174x;
                p445vi.l<Object> lVar = p447w1.H.f80111a[29];
                ((p447w1.L) obj).d(k10, (List) obj2);
                return Unit.f62964a;
            case 11:
                C7015c.d dVar = (C7015c.d) obj;
                C7015c.a aVar2 = (C7015c.a) dVar.f86357a;
                p507z1.S s10 = (p507z1.S) obj2;
                if (aVar2 instanceof AbstractC7027o.b) {
                    AbstractC7027o.b bVar = (AbstractC7027o.b) aVar2;
                    if (bVar.f86388b == null) {
                        return C7015c.d.a(dVar, new AbstractC7027o.b(bVar.f86387a, s10, bVar.f86389c), 0, 0, 14);
                    }
                }
                if (!(aVar2 instanceof AbstractC7027o.a)) {
                    return dVar;
                }
                AbstractC7027o.a aVar3 = (AbstractC7027o.a) aVar2;
                return aVar3.f86385b == null ? C7015c.d.a(dVar, new AbstractC7027o.a(aVar3.f86384a, s10, aVar3.f86386c), 0, 0, 14) : dVar;
            default:
                ((ReplayInAppFragment) obj2).onOptionsItemSelected(new MenuItemC3531b0(((Integer) obj).intValue()));
                return Unit.f62964a;
        }
    }
}
