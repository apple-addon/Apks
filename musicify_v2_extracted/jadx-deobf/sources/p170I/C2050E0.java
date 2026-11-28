package p170I;

import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.C13644b;
import com.apple.android.music.player.C13906z0;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.stores.AccountStore;
import dk.AbstractC18181i;
import dk.C18173a;
import dk.C18180h;
import dk.InterfaceC18177e;
import fk.C18566o0;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4298l;
import p429Ua.C6684I;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p438V0.InterfaceC6957C;
import p449Vb.C7109N;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p569bk.C10094f;
import p620ea.C18261a;
import p639fa.C18431a;
import p785o0.C20945o;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.C24266g;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;
import p984z0.C25549S;
import p984z0.InterfaceC25617r0;
import p985z1.AbstractC25684o;
import p985z1.C25658P;
import p985z1.C25659Q;
import p985z1.C25660S;
import p985z1.C25665X;
import p985z1.C25672c;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: I.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2050E0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6665a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6666b;

    public /* synthetic */ C2050E0(Object obj, int i10) {
        this.f6665a = i10;
        this.f6666b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0122  */
    /* JADX WARN: Code duplicated, block: B:50:0x0126  */
    /* JADX WARN: Code duplicated, block: B:52:0x0129  */
    /* JADX WARN: Code duplicated, block: B:55:0x012e  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C13644b c13644b;
        C13906z0 c13906z0;
        C25659Q c25659q = null;
        Object obj2 = this.f6666b;
        switch (this.f6665a) {
            case 0:
                return new C2070O0((C2046C0) obj2);
            case 1:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                return new C6684I((Map) obj2);
            case 2:
                C18173a buildSerialDescriptor = (C18173a) obj;
                C19981l.m26525g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                buildSerialDescriptor.m24194a("type", C18566o0.f59892b, (12 & 8) == 0);
                StringBuilder sb2 = new StringBuilder("kotlinx.serialization.Polymorphic<");
                C10094f c10094f = (C10094f) obj2;
                sb2.append(c10094f.f36911a.mo26515i());
                sb2.append('>');
                buildSerialDescriptor.m24194a("value", C18180h.m24206c(sb2.toString(), AbstractC18181i.a.f58486a, new InterfaceC18177e[0], new C7109N(4)), (12 & 8) == 0);
                List<? extends Annotation> list = c10094f.f36912b;
                C19981l.m26525g(list, "<set-?>");
                buildSerialDescriptor.f58452b = list;
                return Unit.f64582a;
            case 3:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                drawWithContent.mo10035Z1();
                InterfaceC7568e.m10037J1(drawWithContent, (AbstractC7014v) obj2, 0L, 0L, 0.0f, null, null, 6, 62);
                return Unit.f64582a;
            case 4:
                CustomTextView.C12051c c12051c = CustomTextView.f43435T;
                ((CustomTextView) obj2).m16117i();
                return Unit.f64582a;
            case 5:
                MediaEntity itemToRemove = (MediaEntity) obj;
                int i10 = LibraryPinsFragment.f45101Q;
                C19981l.m26525g(itemToRemove, "itemToRemove");
                ((LibraryPinsFragment) obj2).m16513A1(itemToRemove);
                return Unit.f64582a;
            case 6:
                List<C18431a> list2 = (List) obj;
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) obj2;
                C13644b c13644b2 = newPlayerQueueViewFragment.f47773u0;
                if (c13644b2 == null) {
                    C19981l.m26531m("itemTouchHelper");
                    throw null;
                }
                C13906z0 c13906z1 = c13644b2.f47607C;
                if (c13906z1 != null) {
                    C19981l.m26523e(c13906z1, "null cannot be cast to non-null type com.apple.android.music.player.NewUpNextTouchCallback");
                    if (c13906z1.f48461l) {
                        c13644b = newPlayerQueueViewFragment.f47773u0;
                        if (c13644b != null) {
                            C19981l.m26531m("itemTouchHelper");
                            throw null;
                        }
                        C13906z0 c13906z2 = c13644b.f47607C;
                        c13906z0 = c13906z2 != null ? c13906z2 : null;
                        if (c13906z0 != null) {
                            c13906z0.f48453H = true;
                        }
                    } else {
                        C18261a c18261a = newPlayerQueueViewFragment.f47772t0;
                        if (c18261a == null) {
                            C19981l.m26531m("adapter");
                            throw null;
                        }
                        c18261a.mo13787x(list2);
                    }
                } else {
                    c13644b = newPlayerQueueViewFragment.f47773u0;
                    if (c13644b != null) {
                        C19981l.m26531m("itemTouchHelper");
                        throw null;
                    }
                    C13906z0 c13906z3 = c13644b.f47607C;
                    if (c13906z3 != null) {
                    }
                    if (c13906z0 != null) {
                        c13906z0.f48453H = true;
                    }
                }
                return Unit.f64582a;
            case 7:
                return Boolean.valueOf(AccountStore.addAccount$lambda$8$lambda$6((Account) obj2, (Account) obj));
            case 8:
                ((InterfaceC25617r0) obj2).mo31949f((int) (((C4298l) obj).f14589a & 4294967295L));
                return Unit.f64582a;
            case 9:
                List list3 = (List) obj;
                C20945o c20945o = (C20945o) obj2;
                C25659Q c25659q2 = c20945o.m27536s2().f68001n;
                if (c25659q2 != null) {
                    C25658P c25658p = c25659q2.f88231a;
                    C25665X c25665x = c20945o.f68069M;
                    InterfaceC6957C interfaceC6957C = c20945o.f68079b0;
                    c25659q = new C25659Q(new C25658P(c25658p.f88221a, C25665X.m31995e(c25665x, interfaceC6957C != null ? interfaceC6957C.mo9332a() : C7017y.f23612i, 0L, null, null, null, 0L, null, 0, 0L, 16777214), c25658p.f88223c, c25658p.f88224d, c25658p.f88225e, c25658p.f88226f, c25658p.f88227g, c25658p.f88228h, c25658p.f88229i, c25658p.f88230j), c25659q2.f88232b, c25659q2.f88233c);
                    list3.add(c25659q);
                }
                return Boolean.valueOf(c25659q != null);
            case 10:
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                C24252K<List<C24266g>> c24252k = C24275p.f82001x;
                InterfaceC23823l<Object> interfaceC23823l = C24249H.f81936a[29];
                ((InterfaceC24253L) obj).mo11527d(c24252k, (List) obj2);
                return Unit.f64582a;
            case 11:
                C25672c.d dVar = (C25672c.d) obj;
                C25672c.a aVar = (C25672c.a) dVar.f88275a;
                C25660S c25660s = (C25660S) obj2;
                if (aVar instanceof AbstractC25684o.b) {
                    AbstractC25684o.b bVar = (AbstractC25684o.b) aVar;
                    if (bVar.f88306b == null) {
                        return C25672c.d.m32026a(dVar, new AbstractC25684o.b(bVar.f88305a, c25660s, bVar.f88307c), 0, 0, 14);
                    }
                }
                if (!(aVar instanceof AbstractC25684o.a)) {
                    return dVar;
                }
                AbstractC25684o.a aVar2 = (AbstractC25684o.a) aVar;
                return aVar2.f88303b == null ? C25672c.d.m32026a(dVar, new AbstractC25684o.a(aVar2.f88302a, c25660s, aVar2.f88304c), 0, 0, 14) : dVar;
            default:
                ((ReplayInAppFragment) obj2).onOptionsItemSelected(new MenuItemC12124b0(((Integer) obj).intValue()));
                return Unit.f64582a;
        }
    }
}
