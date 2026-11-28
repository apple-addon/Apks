package p100ea;

import J3.C1358q;
import J4.C1483x;
import J4.r4;
import Nj.C1699g;
import Nj.Y;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C3884b;
import com.apple.android.music.player.C3979z0;
import com.apple.android.music.player.E0;
import com.apple.android.music.player.L0;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.a1;
import com.apple.android.music.player.e1;
import com.apple.android.music.utils.F;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;
import p121fa.b;
import p121fa.d;
import p121fa.e;
import p121fa.f;
import p142ga.c;
import p142ga.g;
import p142ga.h;
import p142ga.i;
import p142ga.k;
import p142ga.m;
import p142ga.o;
import p142ga.p;
import p338q8.AbstractC5851d1;
import p338q8.AbstractC5863dd;
import p338q8.B3;
import p338q8.B6;
import p338q8.Bd;
import p338q8.Ca;
import p338q8.D6;
import p338q8.Dd;
import p338q8.F6;
import p338q8.H6;
import p338q8.Sb;
import p509z3.C7059w;
import p509z3.M;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends v<p121fa.a, h> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f57189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C f57190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e1 f57191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PlayerActivityViewModel f57192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LayoutInflater f57193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final E0 f57194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f57195k;
    public ArrayList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f57196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f57197n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, C c10, e1 viewController, PlayerActivityViewModel playerActivityViewModel) {
        super(c.f57199a);
        l.g(viewController, "viewController");
        l.g(playerActivityViewModel, "playerActivityViewModel");
        this.f57189e = context;
        this.f57190f = c10;
        this.f57191g = viewController;
        this.f57192h = playerActivityViewModel;
        this.f57193i = LayoutInflater.from(context);
        this.f57194j = new E0(null, viewController);
        this.l = new ArrayList();
    }

    public final void A(int i10, int i11, boolean z10) {
        int i12 = 1;
        if (!z10) {
            if (i10 != i11 && i10 >= 0 && i10 < this.l.size() && i11 >= 0 && i11 < this.l.size()) {
                if (i10 < i11) {
                    Collections.rotate(this.l.subList(i10, i11 + 1), -1);
                } else {
                    Collections.rotate(this.l.subList(i11, i10 + 1), 1);
                }
                this.f33237a.c(i10, i11);
                Context context = this.f57189e;
                Object systemService = context.getSystemService("accessibility");
                l.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                p121fa.a aVar = (p121fa.a) this.l.get(i10);
                if (accessibilityManager.isEnabled() && (aVar instanceof e)) {
                    accessibilityManager.interrupt();
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                    CharSequence charSequence = ((e) aVar).f58065b.f86992d.f87169a;
                    String string = i10 < i11 ? context.getString(R.string.after) : context.getString(R.string.before);
                    l.d(string);
                    accessibilityEventObtain.getText().add(string + " " + ((Object) charSequence));
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                    return;
                }
                return;
            }
            return;
        }
        int iZ = i10 - z(i10);
        int iZ2 = i11 - z(i11);
        e1 e1Var = this.f57191g;
        C1483x mediaBrowser = e1Var.getMediaBrowser();
        C3979z0 c3979z0 = ((C3884b) e1Var.f46402W).f46336C;
        if (mediaBrowser == null || c3979z0.f47174H) {
            return;
        }
        M currentTimeline = mediaBrowser.getCurrentTimeline();
        if (currentTimeline.o() > 1 && iZ != -1 && iZ <= currentTimeline.o()) {
            int iZ3 = mediaBrowser.Z() + 1;
            M.d dVar = new M.d();
            C7059w c7059w = currentTimeline.m(iZ + iZ3, dVar, 0L).f86534c;
            int i13 = iZ3 + iZ2;
            C7059w c7059w2 = currentTimeline.m(i13, dVar, 0L).f86534c;
            if (iZ2 == 0) {
                i12 = 2;
            } else if (iZ2 <= 0 || i13 >= currentTimeline.o()) {
                currentTimeline.o();
                return;
            }
            Bundle bundle = c7059w.f86992d.f87167J;
            Bundle bundle2 = c7059w2.f86992d.f87167J;
            if (bundle == null || bundle2 == null) {
                return;
            }
            Bundle bundle3 = new Bundle(3);
            bundle3.putLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID, bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID));
            bundle3.putLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID_TARGET, bundle2.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID));
            bundle3.putInt(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_MOVE_TARGET_TYPE, i12);
            mediaBrowser.q0(new r4(MediaSessionConstants.COMMAND_MOVE_QUEUE_ITEM, bundle3), bundle3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int i10) {
        return w(i10).f58061a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        h hVar = (h) d10;
        p121fa.a aVarW = w(i10);
        boolean z10 = hVar instanceof p142ga.e;
        final e1 controller = this.f57191g;
        if (z10) {
            l.g(controller, "controller");
            ((p142ga.e) hVar).f58679u.o0(controller);
            return;
        }
        boolean z11 = hVar instanceof g;
        final C lifecycleOwner = this.f57190f;
        if (z11 && (aVarW instanceof d)) {
            final g gVar = (g) hVar;
            d playerHistoryQueueItem = (d) aVarW;
            l.g(playerHistoryQueueItem, "playerHistoryQueueItem");
            l.g(controller, "controller");
            l.g(lifecycleOwner, "lifecycleOwner");
            AbstractC5863dd abstractC5863dd = gVar.f58685v;
            final CollectionItemView collectionItemView = playerHistoryQueueItem.f58064b;
            abstractC5863dd.o0(collectionItemView);
            ConstraintLayout constraintLayout = abstractC5863dd.f72169Y;
            constraintLayout.setTag(R.id.queue_view_holder, gVar);
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: ga.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g gVar2 = gVar;
                    e1 e1Var = controller;
                    C1483x mediaBrowser = e1Var.getMediaBrowser();
                    Context context = gVar2.f58684u;
                    CollectionItemView item = collectionItemView;
                    if (mediaBrowser == null) {
                        L0 l10 = L0.f45981a;
                        l.g(item, "item");
                        l.g(context, "context");
                        L0.s(6, -1, context, item);
                        return;
                    }
                    if (e1Var.f46401V.f46302Y) {
                        L0.C(item, context, e1Var.f41704x, 1, new a1(item, mediaBrowser, lifecycleOwner));
                        return;
                    }
                    L0 l11 = L0.f45981a;
                    l.g(item, "item");
                    l.g(context, "context");
                    L0.s(1, -1, context, item);
                }
            });
            return;
        }
        if (hVar instanceof p142ga.l) {
            l.g(controller, "controller");
            ((p142ga.l) hVar).f58691u.o0(controller);
            return;
        }
        if (hVar instanceof p142ga.a) {
            l.g(controller, "viewController");
            ((p142ga.a) hVar).f58676u.o0(controller);
            return;
        }
        if ((hVar instanceof i) && (aVarW instanceof f)) {
            f item = (f) aVarW;
            l.g(item, "item");
            l.g(lifecycleOwner, "lifecycleOwner");
            Ca ca2 = ((i) hVar).f58686u;
            ca2.g0(lifecycleOwner);
            ca2.o0(item.f58066b);
            return;
        }
        if ((hVar instanceof c) && (aVarW instanceof b)) {
            b item2 = (b) aVarW;
            l.g(item2, "item");
            l.g(lifecycleOwner, "lifecycleOwner");
            H6 h10 = ((c) hVar).f58677u;
            h10.g0(lifecycleOwner);
            h10.o0(item2.f58062c);
            return;
        }
        boolean z12 = true;
        if ((hVar instanceof p) && (aVarW instanceof e)) {
            p pVar = (p) hVar;
            e playerQueueItem = (e) aVarW;
            boolean z13 = this.f57195k;
            l.g(playerQueueItem, "playerQueueItem");
            l.g(controller, "controller");
            l.g(lifecycleOwner, "lifecycleOwner");
            final C7059w c7059w = playerQueueItem.f58065b;
            y yVar = c7059w.f86992d;
            Uri uri = yVar.f87181n;
            String string = uri != null ? uri.toString() : null;
            Bundle bundle = yVar.f87167J;
            if (bundle != null && bundle.containsKey(MediaSessionConstants.METADATA_KEY_COLLECTION_PERSISTENT_ID)) {
                Long lValueOf = Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_COLLECTION_PERSISTENT_ID));
                if (p179i7.a.i(lValueOf.longValue())) {
                    string = p179i7.a.f(lValueOf.longValue());
                }
            }
            Context context = pVar.f58700u;
            Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt(MediaSessionConstants.METADATA_KEY_ARTWORK_BACKGROUND_COLOR, context.getResources().getColor(R.color.artwork_background_color))) : null;
            if (numValueOf != null && numValueOf.intValue() == -1) {
                numValueOf = Integer.valueOf(context.getResources().getColor(R.color.artwork_background_color));
            }
            Dd dd2 = pVar.f58701v;
            dd2.s0(c7059w);
            dd2.setArtworkUrl(string);
            l.d(numValueOf);
            dd2.setArtworkBGColor(F.j(numValueOf.intValue()));
            dd2.p0(controller);
            dd2.setEditable(z13);
            dd2.q0(bundle != null && bundle.getInt(MediaSessionConstants.METADATA_KEY_IS_EXPLICIT, 0) == 1);
            C1699g.c(E.a.g(lifecycleOwner), Y.f13596a, null, new o(c7059w, pVar, null), 2);
            ConstraintLayout constraintLayout2 = dd2.f69806d0;
            constraintLayout2.setTag(R.id.queue_view_holder, pVar);
            constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: ga.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    controller.F0(c7059w);
                }
            });
            return;
        }
        if (!(hVar instanceof k) || !(aVarW instanceof e)) {
            if (!(hVar instanceof p142ga.d)) {
                if ((hVar instanceof m) && (aVarW instanceof p121fa.g)) {
                    p121fa.g item3 = (p121fa.g) aVarW;
                    l.g(item3, "item");
                    l.g(lifecycleOwner, "lifecycleOwner");
                    Sb sb2 = ((m) hVar).f58692u;
                    sb2.g0(lifecycleOwner);
                    sb2.o0(item3.f58067b);
                    return;
                }
                return;
            }
            p142ga.d dVar = (p142ga.d) hVar;
            l.g(controller, "controller");
            Y0 y10 = controller.f46401V;
            boolean z14 = (y10 == null || y10.f46293H == 0) ? false : true;
            boolean z15 = y10 != null && y10.f46304a;
            boolean z16 = (y10 == null || y10.f46296Q) ? false : true;
            boolean z17 = (y10 == null || y10.f46294L == 1) ? false : true;
            if (!z15 && !z14 && !z17 && !z16) {
                z12 = false;
            }
            dVar.f58678u.o0(z12);
            return;
        }
        k kVar = (k) hVar;
        e playerQueueItem2 = (e) aVarW;
        boolean z18 = this.f57195k;
        l.g(playerQueueItem2, "playerQueueItem");
        l.g(controller, "controller");
        final C7059w c7059w2 = playerQueueItem2.f58065b;
        y yVar2 = c7059w2.f86992d;
        Uri uri2 = yVar2.f87181n;
        String string2 = uri2 != null ? uri2.toString() : null;
        Bundle bundle2 = yVar2.f87167J;
        if (bundle2 != null && bundle2.containsKey(MediaSessionConstants.METADATA_KEY_COLLECTION_PERSISTENT_ID)) {
            Long lValueOf2 = Long.valueOf(bundle2.getLong(MediaSessionConstants.METADATA_KEY_COLLECTION_PERSISTENT_ID));
            if (p179i7.a.i(lValueOf2.longValue())) {
                string2 = p179i7.a.f(lValueOf2.longValue());
            }
        }
        Context context2 = kVar.f58689u;
        Integer numValueOf2 = bundle2 != null ? Integer.valueOf(bundle2.getInt(MediaSessionConstants.METADATA_KEY_ARTWORK_BACKGROUND_COLOR, context2.getResources().getColor(R.color.artwork_background_color))) : null;
        if (numValueOf2 != null && numValueOf2.intValue() == -1) {
            numValueOf2 = Integer.valueOf(context2.getResources().getColor(R.color.artwork_background_color));
        }
        Bd bd2 = kVar.f58690v;
        bd2.q0(c7059w2);
        bd2.setArtworkUrl(string2);
        l.d(numValueOf2);
        bd2.setArtworkBGColor(F.j(numValueOf2.intValue()));
        bd2.o0(controller);
        bd2.setEditable(z18);
        bd2.p0(bundle2 != null && bundle2.getInt(MediaSessionConstants.METADATA_KEY_IS_EXPLICIT, 0) == 1);
        ConstraintLayout constraintLayout3 = bd2.f69667b0;
        constraintLayout3.setTag(R.id.queue_view_holder, kVar);
        constraintLayout3.setOnClickListener(new View.OnClickListener() { // from class: ga.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                controller.F0(c7059w2);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) throws Exception {
        Context context = this.f57189e;
        E0 e10 = this.f57194j;
        LayoutInflater layoutInflater = this.f57193i;
        switch (i10) {
            case 0:
                ViewDataBinding viewDataBindingD = androidx.databinding.g.d(layoutInflater, R.layout.header_queue_history, viewGroup, false, androidx.databinding.g.f30585b);
                l.f(viewDataBindingD, "inflate(...)");
                return new p142ga.e((D6) viewDataBindingD);
            case 1:
                ViewDataBinding viewDataBindingD2 = androidx.databinding.g.d(layoutInflater, R.layout.small_list_d_history_item, viewGroup, false, e10);
                l.f(viewDataBindingD2, "inflate(...)");
                return new g(context, (AbstractC5863dd) viewDataBindingD2);
            case 2:
            case 10:
            default:
                throw new Exception();
            case 3:
                ViewDataBinding viewDataBindingD3 = androidx.databinding.g.d(layoutInflater, R.layout.header_queue_section, viewGroup, false, e10);
                l.f(viewDataBindingD3, "inflate(...)");
                return new p142ga.l((F6) viewDataBindingD3);
            case 4:
            case 7:
            case 9:
                if (this.f57192h.getSharePlayConnected()) {
                    ViewDataBinding viewDataBindingD4 = androidx.databinding.g.d(layoutInflater, R.layout.small_list_d_upnext_shareplay_item, viewGroup, false, e10);
                    l.f(viewDataBindingD4, "inflate(...)");
                    return new p(context, (Dd) viewDataBindingD4);
                }
                ViewDataBinding viewDataBindingD5 = androidx.databinding.g.d(layoutInflater, R.layout.small_list_d_upnext_item, viewGroup, false, e10);
                l.f(viewDataBindingD5, "inflate(...)");
                return new k(context, (Bd) viewDataBindingD5, i10);
            case 5:
                ViewDataBinding viewDataBindingD6 = androidx.databinding.g.d(layoutInflater, R.layout.button_add_to_queue, viewGroup, false, e10);
                l.f(viewDataBindingD6, "inflate(...)");
                return new p142ga.a((AbstractC5851d1) viewDataBindingD6);
            case 6:
                ViewDataBinding viewDataBindingD7 = androidx.databinding.g.d(layoutInflater, R.layout.header_queue_up_next, viewGroup, false, e10);
                l.f(viewDataBindingD7, "inflate(...)");
                return new c((H6) viewDataBindingD7);
            case 8:
                ViewDataBinding viewDataBindingD8 = androidx.databinding.g.d(layoutInflater, R.layout.header_queue_autoplay, viewGroup, false, e10);
                l.f(viewDataBindingD8, "inflate(...)");
                return new p142ga.b((B6) viewDataBindingD8);
            case 11:
                ViewDataBinding viewDataBindingD9 = androidx.databinding.g.d(layoutInflater, R.layout.empty_upnext_message, viewGroup, false, e10);
                l.f(viewDataBindingD9, "inflate(...)");
                return new p142ga.d((B3) viewDataBindingD9);
            case 12:
                ViewDataBinding viewDataBindingD10 = androidx.databinding.g.d(layoutInflater, R.layout.number_of_song_indicator, viewGroup, false, e10);
                l.f(viewDataBindingD10, "inflate(...)");
                return new i((Ca) viewDataBindingD10);
            case 13:
                ViewDataBinding viewDataBindingD11 = androidx.databinding.g.d(layoutInflater, R.layout.repeat_mode_indicator_message, viewGroup, false, e10);
                l.f(viewDataBindingD11, "inflate(...)");
                return new m((Sb) viewDataBindingD11);
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final void x(List<p121fa.a> list) {
        if (list == null) {
            list = x.f36258a;
        }
        ArrayList arrayListO0 = p042bi.v.O0(list);
        this.l = arrayListO0;
        int i10 = 0;
        int i11 = 0;
        for (Object obj : arrayListO0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                p042bi.o.z();
                throw null;
            }
            if (((p121fa.a) obj) instanceof e) {
                this.f57196m = i11;
                break;
            }
            i11 = i12;
        }
        for (Object obj2 : this.l) {
            int i13 = i10 + 1;
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            p121fa.a aVar = (p121fa.a) obj2;
            if ((aVar instanceof p121fa.c) && aVar.f58061a != 0) {
                this.f57197n = i10;
                break;
            }
            i10 = i13;
        }
        super.x(this.l);
    }

    public final Integer y(int i10) {
        if (i10 < 0 || (w(i10) instanceof d)) {
            return 1;
        }
        p121fa.a aVarW = w(i10);
        if (aVarW instanceof p121fa.c) {
            return Integer.valueOf(((p121fa.c) aVarW).f58063b);
        }
        throw new IllegalArgumentException(C1358q.d(i10, "position (", ") is not a header"));
    }

    public final int z(int i10) {
        int i11 = 0;
        int i12 = 0;
        for (Object obj : this.l) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                p042bi.o.z();
                throw null;
            }
            if (!(((p121fa.a) obj) instanceof e)) {
                i12++;
            }
            if (i11 == i10) {
                return i12;
            }
            i11 = i13;
        }
        return 0;
    }
}
