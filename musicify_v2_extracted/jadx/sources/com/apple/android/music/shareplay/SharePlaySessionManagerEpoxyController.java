package com.apple.android.music.shareplay;

import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.C3257c1;
import com.apple.android.music.R;
import com.apple.android.music.player.X;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.n;
import p338q8.Dc;
import p387si.c;
import p458wc.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lwc/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "participants", "", "buildModels", "([Lwc/a;)V", "Landroid/content/Context;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharePlaySessionManagerEpoxyController extends TypedEpoxyController<a[]> {
    public static final int $stable = 8;
    private static final String TAG = "SharePlaySessionManagerEpoxyController";
    private final Context context;

    public SharePlaySessionManagerEpoxyController(Context context) {
        l.g(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$3$lambda$2(C3257c1 c3257c1, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        Dc dc2 = viewDataBinding instanceof Dc ? (Dc) viewDataBinding : null;
        if (dc2 != null) {
            dc2.f69786Y.setOnClickListener(new Wa.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$3$lambda$2$lambda$1$lambda$0(View view) {
        X.a().b().b();
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(a[] participants) {
        l.g(participants, "participants");
        int length = participants.length;
        C3257c1 c3257c1 = new C3257c1();
        c3257c1.p("active_users_item");
        Integer numValueOf = Integer.valueOf(R.drawable.np_wrangler_carplay);
        c3257c1.t();
        c3257c1.l = numValueOf;
        String quantityString = this.context.getResources().getQuantityString(R.plurals.shareplay_active_number, length, Integer.valueOf(length));
        c3257c1.t();
        c3257c1.f38408x = quantityString;
        Boolean bool = Boolean.TRUE;
        c3257c1.t();
        c3257c1.f38403H = bool;
        Cg.a aVar = new Cg.a(3);
        c3257c1.t();
        c3257c1.f38407k = aVar;
        add(c3257c1);
        for (a aVar2 : participants) {
            C3257c1 c3257c2 = new C3257c1();
            String str = aVar2.f82298a;
            c.f75702a.getClass();
            c3257c2.p("listItem" + str + c.f75703b.b());
            String str2 = aVar2.f82301d;
            c3257c2.t();
            c3257c2.f38408x = str2;
            String string = this.context.getString(R.string.shareplay_connected_label);
            c3257c2.t();
            c3257c2.f38409y = string;
            c3257c2.t();
            c3257c2.l = null;
            String str3 = aVar2.f82305h;
            c3257c2.t();
            c3257c2.f38405M = str3;
            String str4 = aVar2.f82305h;
            if (str4 == null || str4.length() == 0) {
                c3257c2.t();
                c3257c2.f38406Q = str2;
            }
            if (n.Y(participants, aVar2) == participants.length - 1) {
                Boolean bool2 = Boolean.TRUE;
                c3257c2.t();
                c3257c2.f38404L = bool2;
            }
            add(c3257c2);
        }
    }
}
