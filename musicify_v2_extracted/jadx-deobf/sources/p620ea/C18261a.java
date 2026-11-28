package p620ea;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.AbstractC9453v;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13643a1;
import com.apple.android.music.player.C13644b;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.C13906z0;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import com.google.android.exoplayer2.C16311C;
import ga.AbstractC18701h;
import ga.C18694a;
import ga.C18695b;
import ga.C18696c;
import ga.C18697d;
import ga.C18698e;
import ga.C18700g;
import ga.C18702i;
import ga.C18704k;
import ga.C18705l;
import ga.C18706m;
import ga.C18708o;
import ga.C18709p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p195J3.C2519q;
import p196J4.C2775r4;
import p196J4.C2806x;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p639fa.C18431a;
import p639fa.C18432b;
import p639fa.C18433c;
import p639fa.C18434d;
import p639fa.C18435e;
import p639fa.C18436f;
import p639fa.C18437g;
import p689i7.C19116a;
import p829q8.AbstractC21890B3;
import p829q8.AbstractC21893B6;
import p829q8.AbstractC21900Bd;
import p829q8.AbstractC21914Ca;
import p829q8.AbstractC21927D6;
import p829q8.AbstractC21934Dd;
import p829q8.AbstractC21961F6;
import p829q8.AbstractC21995H6;
import p829q8.AbstractC22186Sb;
import p829q8.AbstractC22366d1;
import p829q8.AbstractC22378dd;
import p987z3.AbstractC25712M;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: ea.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18261a extends AbstractC9453v<C18431a, AbstractC18701h> {

    /* JADX INFO: renamed from: e */
    public final Context f58704e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9131C f58705f;

    /* JADX INFO: renamed from: g */
    public final C13655e1 f58706g;

    /* JADX INFO: renamed from: h */
    public final PlayerActivityViewModel f58707h;

    /* JADX INFO: renamed from: i */
    public final LayoutInflater f58708i;

    /* JADX INFO: renamed from: j */
    public final C13592E0 f58709j;

    /* JADX INFO: renamed from: k */
    public boolean f58710k;

    /* JADX INFO: renamed from: l */
    public ArrayList f58711l;

    /* JADX INFO: renamed from: m */
    public int f58712m;

    /* JADX INFO: renamed from: n */
    public int f58713n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18261a(Context context, InterfaceC9131C interfaceC9131C, C13655e1 viewController, PlayerActivityViewModel playerActivityViewModel) {
        super(C18263c.f58715a);
        C19981l.m26525g(viewController, "viewController");
        C19981l.m26525g(playerActivityViewModel, "playerActivityViewModel");
        this.f58704e = context;
        this.f58705f = interfaceC9131C;
        this.f58706g = viewController;
        this.f58707h = playerActivityViewModel;
        this.f58708i = LayoutInflater.from(context);
        this.f58709j = new C13592E0(null, viewController);
        this.f58711l = new ArrayList();
    }

    /* JADX INFO: renamed from: A */
    public final void m24263A(int i10, int i11, boolean z10) {
        int i12 = 1;
        if (!z10) {
            if (i10 != i11 && i10 >= 0 && i10 < this.f58711l.size() && i11 >= 0 && i11 < this.f58711l.size()) {
                if (i10 < i11) {
                    Collections.rotate(this.f58711l.subList(i10, i11 + 1), -1);
                } else {
                    Collections.rotate(this.f58711l.subList(i11, i10 + 1), 1);
                }
                this.f33741a.m13543c(i10, i11);
                Context context = this.f58704e;
                Object systemService = context.getSystemService("accessibility");
                C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                C18431a c18431a = (C18431a) this.f58711l.get(i10);
                if (accessibilityManager.isEnabled() && (c18431a instanceof C18435e)) {
                    accessibilityManager.interrupt();
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                    CharSequence charSequence = ((C18435e) c18431a).f59610b.f88928d.f89110a;
                    String string = i10 < i11 ? context.getString(R.string.after) : context.getString(R.string.before);
                    C19981l.m26522d(string);
                    accessibilityEventObtain.getText().add(string + " " + ((Object) charSequence));
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                    return;
                }
                return;
            }
            return;
        }
        int iM24265z = i10 - m24265z(i10);
        int iM24265z2 = i11 - m24265z(i11);
        C13655e1 c13655e1 = this.f58706g;
        C2806x mediaBrowser = c13655e1.getMediaBrowser();
        C13906z0 c13906z0 = ((C13644b) c13655e1.f47673W).f47607C;
        if (mediaBrowser == null || c13906z0.f48453H) {
            return;
        }
        AbstractC25712M currentTimeline = mediaBrowser.getCurrentTimeline();
        if (currentTimeline.mo3618o() > 1 && iM24265z != -1 && iM24265z <= currentTimeline.mo3618o()) {
            int iMo4095Z = mediaBrowser.mo4095Z() + 1;
            AbstractC25712M.d dVar = new AbstractC25712M.d();
            C25744w c25744w = currentTimeline.mo3571m(iM24265z + iMo4095Z, dVar, 0L).f88455c;
            int i13 = iMo4095Z + iM24265z2;
            C25744w c25744w2 = currentTimeline.mo3571m(i13, dVar, 0L).f88455c;
            if (iM24265z2 == 0) {
                i12 = 2;
            } else if (iM24265z2 <= 0 || i13 >= currentTimeline.mo3618o()) {
                currentTimeline.mo3618o();
                return;
            }
            Bundle bundle = c25744w.f88928d.f89108J;
            Bundle bundle2 = c25744w2.f88928d.f89108J;
            if (bundle == null || bundle2 == null) {
                return;
            }
            Bundle bundle3 = new Bundle(3);
            bundle3.putLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID, bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID));
            bundle3.putLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID_TARGET, bundle2.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID));
            bundle3.putInt(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_MOVE_TARGET_TYPE, i12);
            mediaBrowser.m4128q0(new C2775r4(MediaSessionConstants.COMMAND_MOVE_QUEUE_ITEM, bundle3), bundle3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: f */
    public final int mo10768f(int i10) {
        return m13786w(i10).f59606a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        AbstractC18701h abstractC18701h = (AbstractC18701h) abstractC9399D;
        C18431a c18431aM13786w = m13786w(i10);
        boolean z10 = abstractC18701h instanceof C18698e;
        final C13655e1 controller = this.f58706g;
        if (z10) {
            C19981l.m26525g(controller, "controller");
            ((C18698e) abstractC18701h).f60234u.mo28586o0(controller);
            return;
        }
        boolean z11 = abstractC18701h instanceof C18700g;
        final InterfaceC9131C lifecycleOwner = this.f58705f;
        if (z11 && (c18431aM13786w instanceof C18434d)) {
            final C18700g c18700g = (C18700g) abstractC18701h;
            C18434d playerHistoryQueueItem = (C18434d) c18431aM13786w;
            C19981l.m26525g(playerHistoryQueueItem, "playerHistoryQueueItem");
            C19981l.m26525g(controller, "controller");
            C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
            AbstractC22378dd abstractC22378dd = c18700g.f60240v;
            final CollectionItemView collectionItemView = playerHistoryQueueItem.f59609b;
            abstractC22378dd.mo28878o0(collectionItemView);
            ConstraintLayout constraintLayout = abstractC22378dd.f73877Y;
            constraintLayout.setTag(R.id.queue_view_holder, c18700g);
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: ga.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C18700g c18700g2 = c18700g;
                    C13655e1 c13655e1 = controller;
                    C2806x mediaBrowser = c13655e1.getMediaBrowser();
                    Context context = c18700g2.f60239u;
                    CollectionItemView item = collectionItemView;
                    if (mediaBrowser == null) {
                        C13606L0 c13606l0 = C13606L0.f47246a;
                        C19981l.m26525g(item, "item");
                        C19981l.m26525g(context, "context");
                        C13606L0.m17244s(6, -1, context, item);
                        return;
                    }
                    if (c13655e1.f47672V.f47572Y) {
                        C13606L0.m17208C(item, context, c13655e1.f42898x, 1, new C13643a1(item, mediaBrowser, lifecycleOwner));
                        return;
                    }
                    C13606L0 c13606l1 = C13606L0.f47246a;
                    C19981l.m26525g(item, "item");
                    C19981l.m26525g(context, "context");
                    C13606L0.m17244s(1, -1, context, item);
                }
            });
            return;
        }
        if (abstractC18701h instanceof C18705l) {
            C19981l.m26525g(controller, "controller");
            ((C18705l) abstractC18701h).f60247u.mo28600o0(controller);
            return;
        }
        if (abstractC18701h instanceof C18694a) {
            C19981l.m26525g(controller, "viewController");
            ((C18694a) abstractC18701h).f60231u.mo28864o0(controller);
            return;
        }
        if ((abstractC18701h instanceof C18702i) && (c18431aM13786w instanceof C18436f)) {
            C18436f item = (C18436f) c18431aM13786w;
            C19981l.m26525g(item, "item");
            C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
            AbstractC21914Ca abstractC21914Ca = ((C18702i) abstractC18701h).f60241u;
            abstractC21914Ca.mo11685g0(lifecycleOwner);
            abstractC21914Ca.mo28584o0(item.f59611b);
            return;
        }
        if ((abstractC18701h instanceof C18696c) && (c18431aM13786w instanceof C18432b)) {
            C18432b item2 = (C18432b) c18431aM13786w;
            C19981l.m26525g(item2, "item");
            C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
            AbstractC21995H6 abstractC21995H6 = ((C18696c) abstractC18701h).f60232u;
            abstractC21995H6.mo11685g0(lifecycleOwner);
            abstractC21995H6.mo28645o0(item2.f59607c);
            return;
        }
        boolean z12 = true;
        if ((abstractC18701h instanceof C18709p) && (c18431aM13786w instanceof C18435e)) {
            C18709p c18709p = (C18709p) abstractC18701h;
            C18435e playerQueueItem = (C18435e) c18431aM13786w;
            boolean z13 = this.f58710k;
            C19981l.m26525g(playerQueueItem, "playerQueueItem");
            C19981l.m26525g(controller, "controller");
            C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
            final C25744w c25744w = playerQueueItem.f59610b;
            C25746y c25746y = c25744w.f88928d;
            Uri uri = c25746y.f89123n;
            String string = uri != null ? uri.toString() : null;
            Bundle bundle = c25746y.f89108J;
            if (bundle != null && bundle.containsKey(MediaSessionConstants.METADATA_KEY_COLLECTION_PERSISTENT_ID)) {
                Long lValueOf = Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_COLLECTION_PERSISTENT_ID));
                if (C19116a.m25331i(lValueOf.longValue())) {
                    string = C19116a.m25328f(lValueOf.longValue());
                }
            }
            Context context = c18709p.f60257u;
            Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt(MediaSessionConstants.METADATA_KEY_ARTWORK_BACKGROUND_COLOR, context.getResources().getColor(R.color.artwork_background_color))) : null;
            if (numValueOf != null && numValueOf.intValue() == -1) {
                numValueOf = Integer.valueOf(context.getResources().getColor(R.color.artwork_background_color));
            }
            AbstractC21934Dd abstractC21934Dd = c18709p.f60258v;
            abstractC21934Dd.mo28594s0(c25744w);
            abstractC21934Dd.setArtworkUrl(string);
            C19981l.m26522d(numValueOf);
            abstractC21934Dd.setArtworkBGColor(C15493F.m19330j(numValueOf.intValue()));
            abstractC21934Dd.mo28591p0(controller);
            abstractC21934Dd.setEditable(z13);
            abstractC21934Dd.mo28592q0(bundle != null && bundle.getInt(MediaSessionConstants.METADATA_KEY_IS_EXPLICIT, 0) == 1);
            C4101g.m6221c(C0911a.m1575g(lifecycleOwner), C4087Y.f13770a, null, new C18708o(c25744w, c18709p, null), 2);
            ConstraintLayout constraintLayout2 = abstractC21934Dd.f71514d0;
            constraintLayout2.setTag(R.id.queue_view_holder, c18709p);
            constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: ga.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    controller.m17304F0(c25744w);
                }
            });
            return;
        }
        if (!(abstractC18701h instanceof C18704k) || !(c18431aM13786w instanceof C18435e)) {
            if (!(abstractC18701h instanceof C18697d)) {
                if ((abstractC18701h instanceof C18706m) && (c18431aM13786w instanceof C18437g)) {
                    C18437g item3 = (C18437g) c18431aM13786w;
                    C19981l.m26525g(item3, "item");
                    C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
                    AbstractC22186Sb abstractC22186Sb = ((C18706m) abstractC18701h).f60248u;
                    abstractC22186Sb.mo11685g0(lifecycleOwner);
                    abstractC22186Sb.mo28750o0(item3.f59612b);
                    return;
                }
                return;
            }
            C18697d c18697d = (C18697d) abstractC18701h;
            C19981l.m26525g(controller, "controller");
            C13638Y0 c13638y0 = controller.f47672V;
            boolean z14 = (c13638y0 == null || c13638y0.f47563H == 0) ? false : true;
            boolean z15 = c13638y0 != null && c13638y0.f47574a;
            boolean z16 = (c13638y0 == null || c13638y0.f47566Q) ? false : true;
            boolean z17 = (c13638y0 == null || c13638y0.f47564L == 1) ? false : true;
            if (!z15 && !z14 && !z17 && !z16) {
                z12 = false;
            }
            c18697d.f60233u.mo28576o0(z12);
            return;
        }
        C18704k c18704k = (C18704k) abstractC18701h;
        C18435e playerQueueItem2 = (C18435e) c18431aM13786w;
        boolean z18 = this.f58710k;
        C19981l.m26525g(playerQueueItem2, "playerQueueItem");
        C19981l.m26525g(controller, "controller");
        final C25744w c25744w2 = playerQueueItem2.f59610b;
        C25746y c25746y2 = c25744w2.f88928d;
        Uri uri2 = c25746y2.f89123n;
        String string2 = uri2 != null ? uri2.toString() : null;
        Bundle bundle2 = c25746y2.f89108J;
        if (bundle2 != null && bundle2.containsKey(MediaSessionConstants.METADATA_KEY_COLLECTION_PERSISTENT_ID)) {
            Long lValueOf2 = Long.valueOf(bundle2.getLong(MediaSessionConstants.METADATA_KEY_COLLECTION_PERSISTENT_ID));
            if (C19116a.m25331i(lValueOf2.longValue())) {
                string2 = C19116a.m25328f(lValueOf2.longValue());
            }
        }
        Context context2 = c18704k.f60244u;
        Integer numValueOf2 = bundle2 != null ? Integer.valueOf(bundle2.getInt(MediaSessionConstants.METADATA_KEY_ARTWORK_BACKGROUND_COLOR, context2.getResources().getColor(R.color.artwork_background_color))) : null;
        if (numValueOf2 != null && numValueOf2.intValue() == -1) {
            numValueOf2 = Integer.valueOf(context2.getResources().getColor(R.color.artwork_background_color));
        }
        AbstractC21900Bd abstractC21900Bd = c18704k.f60245v;
        abstractC21900Bd.mo28581q0(c25744w2);
        abstractC21900Bd.setArtworkUrl(string2);
        C19981l.m26522d(numValueOf2);
        abstractC21900Bd.setArtworkBGColor(C15493F.m19330j(numValueOf2.intValue()));
        abstractC21900Bd.mo28579o0(controller);
        abstractC21900Bd.setEditable(z18);
        abstractC21900Bd.mo28580p0(bundle2 != null && bundle2.getInt(MediaSessionConstants.METADATA_KEY_IS_EXPLICIT, 0) == 1);
        ConstraintLayout constraintLayout3 = abstractC21900Bd.f71375b0;
        constraintLayout3.setTag(R.id.queue_view_holder, c18704k);
        constraintLayout3.setOnClickListener(new View.OnClickListener() { // from class: ga.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                controller.m17304F0(c25744w2);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) throws Exception {
        Context context = this.f58704e;
        C13592E0 c13592e0 = this.f58709j;
        LayoutInflater layoutInflater = this.f58708i;
        switch (i10) {
            case 0:
                ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(layoutInflater, R.layout.header_queue_history, viewGroup, false, C8878g.f31039b);
                C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
                return new C18698e((AbstractC21927D6) viewDataBindingM11715d);
            case 1:
                ViewDataBinding viewDataBindingM11715d2 = C8878g.m11715d(layoutInflater, R.layout.small_list_d_history_item, viewGroup, false, c13592e0);
                C19981l.m26524f(viewDataBindingM11715d2, "inflate(...)");
                return new C18700g(context, (AbstractC22378dd) viewDataBindingM11715d2);
            case 2:
            case 10:
            default:
                throw new Exception();
            case 3:
                ViewDataBinding viewDataBindingM11715d3 = C8878g.m11715d(layoutInflater, R.layout.header_queue_section, viewGroup, false, c13592e0);
                C19981l.m26524f(viewDataBindingM11715d3, "inflate(...)");
                return new C18705l((AbstractC21961F6) viewDataBindingM11715d3);
            case 4:
            case 7:
            case 9:
                if (this.f58707h.getSharePlayConnected()) {
                    ViewDataBinding viewDataBindingM11715d4 = C8878g.m11715d(layoutInflater, R.layout.small_list_d_upnext_shareplay_item, viewGroup, false, c13592e0);
                    C19981l.m26524f(viewDataBindingM11715d4, "inflate(...)");
                    return new C18709p(context, (AbstractC21934Dd) viewDataBindingM11715d4);
                }
                ViewDataBinding viewDataBindingM11715d5 = C8878g.m11715d(layoutInflater, R.layout.small_list_d_upnext_item, viewGroup, false, c13592e0);
                C19981l.m26524f(viewDataBindingM11715d5, "inflate(...)");
                return new C18704k(context, (AbstractC21900Bd) viewDataBindingM11715d5, i10);
            case 5:
                ViewDataBinding viewDataBindingM11715d6 = C8878g.m11715d(layoutInflater, R.layout.button_add_to_queue, viewGroup, false, c13592e0);
                C19981l.m26524f(viewDataBindingM11715d6, "inflate(...)");
                return new C18694a((AbstractC22366d1) viewDataBindingM11715d6);
            case 6:
                ViewDataBinding viewDataBindingM11715d7 = C8878g.m11715d(layoutInflater, R.layout.header_queue_up_next, viewGroup, false, c13592e0);
                C19981l.m26524f(viewDataBindingM11715d7, "inflate(...)");
                return new C18696c((AbstractC21995H6) viewDataBindingM11715d7);
            case 8:
                ViewDataBinding viewDataBindingM11715d8 = C8878g.m11715d(layoutInflater, R.layout.header_queue_autoplay, viewGroup, false, c13592e0);
                C19981l.m26524f(viewDataBindingM11715d8, "inflate(...)");
                return new C18695b((AbstractC21893B6) viewDataBindingM11715d8);
            case 11:
                ViewDataBinding viewDataBindingM11715d9 = C8878g.m11715d(layoutInflater, R.layout.empty_upnext_message, viewGroup, false, c13592e0);
                C19981l.m26524f(viewDataBindingM11715d9, "inflate(...)");
                return new C18697d((AbstractC21890B3) viewDataBindingM11715d9);
            case 12:
                ViewDataBinding viewDataBindingM11715d10 = C8878g.m11715d(layoutInflater, R.layout.number_of_song_indicator, viewGroup, false, c13592e0);
                C19981l.m26524f(viewDataBindingM11715d10, "inflate(...)");
                return new C18702i((AbstractC21914Ca) viewDataBindingM11715d10);
            case 13:
                ViewDataBinding viewDataBindingM11715d11 = C8878g.m11715d(layoutInflater, R.layout.repeat_mode_indicator_message, viewGroup, false, c13592e0);
                C19981l.m26524f(viewDataBindingM11715d11, "inflate(...)");
                return new C18706m((AbstractC22186Sb) viewDataBindingM11715d11);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC9453v
    /* JADX INFO: renamed from: x */
    public final void mo13787x(List<C18431a> list) {
        if (list == null) {
            list = C10085x.f36819a;
        }
        ArrayList arrayListM14428O0 = C10083v.m14428O0(list);
        this.f58711l = arrayListM14428O0;
        int i10 = 0;
        int i11 = 0;
        for (Object obj : arrayListM14428O0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C10076o.m14396z();
                throw null;
            }
            if (((C18431a) obj) instanceof C18435e) {
                this.f58712m = i11;
                break;
            }
            i11 = i12;
        }
        for (Object obj2 : this.f58711l) {
            int i13 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            C18431a c18431a = (C18431a) obj2;
            if ((c18431a instanceof C18433c) && c18431a.f59606a != 0) {
                this.f58713n = i10;
                break;
            }
            i10 = i13;
        }
        super.mo13787x(this.f58711l);
    }

    /* JADX INFO: renamed from: y */
    public final Integer m24264y(int i10) {
        if (i10 < 0 || (m13786w(i10) instanceof C18434d)) {
            return 1;
        }
        C18431a c18431aM13786w = m13786w(i10);
        if (c18431aM13786w instanceof C18433c) {
            return Integer.valueOf(((C18433c) c18431aM13786w).f59608b);
        }
        throw new IllegalArgumentException(C2519q.m4021d(i10, "position (", ") is not a header"));
    }

    /* JADX INFO: renamed from: z */
    public final int m24265z(int i10) {
        int i11 = 0;
        int i12 = 0;
        for (Object obj : this.f58711l) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                C10076o.m14396z();
                throw null;
            }
            if (!(((C18431a) obj) instanceof C18435e)) {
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
