package com.apple.android.music.commerce.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.library2.C12867q;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.p586ui.modal.C15406X;
import com.apple.android.music.p586ui.modal.C15412a;
import com.apple.android.music.p586ui.modal.ContextMenuImageKt;
import com.apple.android.music.replayinapp.EnumC14507a;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20644s;
import p282N8.C3932d;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p899ue.C23512a;
import p930wa.InterfaceC24556B0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11375Z implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41390a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41391b;

    public /* synthetic */ C11375Z(int i10, int i11, Object obj) {
        this.f41390a = i11;
        this.f41391b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        String string;
        Context context;
        Object obj3 = this.f41391b;
        switch (this.f41390a) {
            case 0:
                Throwable cause = (Throwable) obj;
                C19981l.m26525g(cause, "cause");
                C19981l.m26525g((InterfaceC4052G) obj2, "<unused var>");
                ((WelcomeUpsellFragment) obj3).showLoader(false, false);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int i10 = LibraryPinsFragment.f45101Q;
                ((LibraryPinsFragment) obj3).m16515w1((InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ContextMenuImageKt.m19246a((C15406X) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                C23512a.m29822b((C3932d) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((AbstractC20644s) obj3).m27208f1((InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            default:
                EnumC14507a assetKind = (EnumC14507a) obj;
                Bundle extras = (Bundle) obj2;
                C19981l.m26525g(assetKind, "assetKind");
                C19981l.m26525g(extras, "extras");
                String string2 = extras.getString("KEY_RELATIONSHIP_TITLE");
                int i11 = extras.getInt("KEY_SHELF_INDEX");
                int i12 = ReplayInAppFragment.f49762e;
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) obj3;
                InterfaceC24556B0 value = replayInAppFragment.m18798t1().getSelectedTabStateFlow().getValue();
                replayInAppFragment.getViewController().f42891e = C13332c.m16934e(i11, string2);
                int i13 = ReplayInAppFragment.C14462a.a.f49773a[assetKind.ordinal()];
                if (i13 == 1) {
                    Context context2 = replayInAppFragment.getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.replay_top_genres_page_id, String.valueOf(value != null ? Integer.valueOf(value.getYear()) : null));
                    } else {
                        string = null;
                    }
                } else if (i13 == 2) {
                    Context context3 = replayInAppFragment.getContext();
                    if (context3 != null) {
                        string = context3.getString(R.string.replay_artist_comparison_page_id, String.valueOf(value != null ? Integer.valueOf(value.getYear()) : null));
                    } else {
                        string = null;
                    }
                } else if (i13 == 3) {
                    Context context4 = replayInAppFragment.getContext();
                    if (context4 != null) {
                        string = context4.getString(R.string.replay_album_comparison_page_id, String.valueOf(value != null ? Integer.valueOf(value.getYear()) : null));
                    } else {
                        string = null;
                    }
                } else if (i13 == 4 && (context = replayInAppFragment.getContext()) != null) {
                    string = context.getString(R.string.replay_song_comparison_page_id, String.valueOf(value != null ? Integer.valueOf(value.getYear()) : null));
                } else {
                    string = null;
                }
                EnumC13331b.m16905L(replayInAppFragment.requireContext(), string);
                if (value == null) {
                    Context context5 = replayInAppFragment.getContext();
                    replayInAppFragment.showAlertDialog(new C15412a(context5 != null ? context5.getString(R.string.replay_asset_sharing_error_message) : null, null, new C12867q(replayInAppFragment, 6)));
                } else {
                    replayInAppFragment.m18799u1(value, assetKind);
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C11375Z(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f41390a = i10;
        this.f41391b = componentCallbacksC9028o;
    }
}
