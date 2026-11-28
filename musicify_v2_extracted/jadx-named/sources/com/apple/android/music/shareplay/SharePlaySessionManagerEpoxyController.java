package com.apple.android.music.shareplay;

import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import bi.C10075n;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.C10657c1;
import com.apple.android.music.R;
import com.apple.android.music.player.C13635X;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p060Cg.C0638a;
import p468Wa.ViewOnClickListenerC7431a;
import p829q8.AbstractC21933Dc;
import p932wc.C24676a;
import si.AbstractC23209c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lwc/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "participants", "", "buildModels", "([Lwc/a;)V", "Landroid/content/Context;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SharePlaySessionManagerEpoxyController extends TypedEpoxyController<C24676a[]> {
    public static final int $stable = 8;
    private static final String TAG = "SharePlaySessionManagerEpoxyController";
    private final Context context;

    public SharePlaySessionManagerEpoxyController(Context context) {
        C19981l.m26525g(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$3$lambda$2(C10657c1 c10657c1, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC21933Dc abstractC21933Dc = viewDataBinding instanceof AbstractC21933Dc ? (AbstractC21933Dc) viewDataBinding : null;
        if (abstractC21933Dc != null) {
            abstractC21933Dc.f71494Y.setOnClickListener(new ViewOnClickListenerC7431a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$3$lambda$2$lambda$1$lambda$0(View view) {
        C13635X.m17273a().m17274b().mo10794b();
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(C24676a[] participants) {
        C19981l.m26525g(participants, "participants");
        int length = participants.length;
        C10657c1 c10657c1 = new C10657c1();
        c10657c1.m14988p("active_users_item");
        Integer numValueOf = Integer.valueOf(R.drawable.np_wrangler_carplay);
        c10657c1.m14991t();
        c10657c1.f39576l = numValueOf;
        String quantityString = this.context.getResources().getQuantityString(R.plurals.shareplay_active_number, length, Integer.valueOf(length));
        c10657c1.m14991t();
        c10657c1.f39577x = quantityString;
        Boolean bool = Boolean.TRUE;
        c10657c1.m14991t();
        c10657c1.f39571H = bool;
        C0638a c0638a = new C0638a(3);
        c10657c1.m14991t();
        c10657c1.f39575k = c0638a;
        add(c10657c1);
        for (C24676a c24676a : participants) {
            C10657c1 c10657c2 = new C10657c1();
            String str = c24676a.f84142a;
            AbstractC23209c.f77436a.getClass();
            c10657c2.m14988p("listItem" + str + AbstractC23209c.f77437b.mo29502b());
            String str2 = c24676a.f84145d;
            c10657c2.m14991t();
            c10657c2.f39577x = str2;
            String string = this.context.getString(R.string.shareplay_connected_label);
            c10657c2.m14991t();
            c10657c2.f39578y = string;
            c10657c2.m14991t();
            c10657c2.f39576l = null;
            String str3 = c24676a.f84149h;
            c10657c2.m14991t();
            c10657c2.f39573M = str3;
            String str4 = c24676a.f84149h;
            if (str4 == null || str4.length() == 0) {
                c10657c2.m14991t();
                c10657c2.f39574Q = str2;
            }
            if (C10075n.m14365Y(participants, c24676a) == participants.length - 1) {
                Boolean bool2 = Boolean.TRUE;
                c10657c2.m14991t();
                c10657c2.f39572L = bool2;
            }
            add(c10657c2);
        }
    }
}
