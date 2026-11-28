package p468Wa;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.databinding.C8878g;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.player.C13635X;
import com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15566i1;
import com.google.android.exoplayer2.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p527Z9.InterfaceC8251a;
import p829q8.AbstractC21899Bc;
import p932wc.C24676a;

/* JADX INFO: renamed from: Wa.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"LWa/d;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C7434d extends DialogFragment {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f25170d = 0;

    /* JADX INFO: renamed from: a */
    public b f25171a;

    /* JADX INFO: renamed from: b */
    public String f25172b;

    /* JADX INFO: renamed from: c */
    public AbstractC21899Bc f25173c;

    /* JADX INFO: renamed from: Wa.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ImageView f25175b;

        public a(ImageView imageView) {
            this.f25175b = imageView;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            C7434d c7434d = C7434d.this;
            String str = c7434d.f25172b;
            if (str == null) {
                C19981l.m26531m("url");
                throw null;
            }
            Log.m20256w("d", "Remore Party join url ".concat(str));
            String str2 = c7434d.f25172b;
            if (str2 == null) {
                C19981l.m26531m("url");
                throw null;
            }
            if (str2.length() == 0) {
                return;
            }
            String str3 = c7434d.f25172b;
            if (str3 == null) {
                C19981l.m26531m("url");
                throw null;
            }
            this.f25175b.setImageBitmap(C15566i1.m19453u(view.getMeasuredWidth(), 0, str3));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        AbstractC21899Bc abstractC21899Bc = (AbstractC21899Bc) C8878g.m11715d(inflater, R.layout.shareplay_session_manager_fragment_layout, viewGroup, false, C8878g.f31039b);
        this.f25173c = abstractC21899Bc;
        if (abstractC21899Bc == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ImageView qrCode = abstractC21899Bc.f71369a0;
        C19981l.m26524f(qrCode, "qrCode");
        this.f25172b = C13635X.m17273a().m17274b().mo10797e();
        if (!qrCode.isLaidOut() || qrCode.isLayoutRequested()) {
            qrCode.addOnLayoutChangeListener(new a(qrCode));
        } else {
            String str = this.f25172b;
            if (str == null) {
                C19981l.m26531m("url");
                throw null;
            }
            Log.m20256w("d", "Remore Party join url ".concat(str));
            String str2 = this.f25172b;
            if (str2 == null) {
                C19981l.m26531m("url");
                throw null;
            }
            if (str2.length() != 0) {
                String str3 = this.f25172b;
                if (str3 == null) {
                    C19981l.m26531m("url");
                    throw null;
                }
                qrCode.setImageBitmap(C15566i1.m19453u(qrCode.getMeasuredWidth(), 0, str3));
            }
        }
        AbstractC21899Bc abstractC21899Bc2 = this.f25173c;
        if (abstractC21899Bc2 != null) {
            return abstractC21899Bc2.f31017d;
        }
        C19981l.m26531m("binding");
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC8251a interfaceC8251aM17274b = C13635X.m17273a().m17274b();
        b bVar = this.f25171a;
        if (bVar != null) {
            if (interfaceC8251aM17274b != null) {
                interfaceC8251aM17274b.mo10798f(bVar);
            }
            this.f25171a = null;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(C15557f1.m19406j(getActivity()) ? -2 : -1, -1);
                window.setGravity(80);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.x = 0;
                attributes.y = 0;
                window.setAttributes(attributes);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        AbstractC21899Bc abstractC21899Bc = this.f25173c;
        if (abstractC21899Bc == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        EpoxyRecyclerView participantsRecyclerview = abstractC21899Bc.f71368Z;
        C19981l.m26524f(participantsRecyclerview, "participantsRecyclerview");
        requireContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.m13420v1(1);
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        SharePlaySessionManagerEpoxyController sharePlaySessionManagerEpoxyController = new SharePlaySessionManagerEpoxyController(contextRequireContext);
        participantsRecyclerview.setLayoutManager(linearLayoutManager);
        participantsRecyclerview.setController(sharePlaySessionManagerEpoxyController);
        InterfaceC8251a interfaceC8251aM17274b = C13635X.m17273a().m17274b();
        if (this.f25171a == null) {
            b bVar = new b(sharePlaySessionManagerEpoxyController);
            this.f25171a = bVar;
            interfaceC8251aM17274b.mo10793a(bVar);
        }
        sharePlaySessionManagerEpoxyController.setData(interfaceC8251aM17274b.mo10796d());
        AbstractC21899Bc abstractC21899Bc2 = this.f25173c;
        if (abstractC21899Bc2 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21899Bc2.f71370b0.setOnClickListener(new ViewOnClickListenerC7432b(this, 0));
        AbstractC21899Bc abstractC21899Bc3 = this.f25173c;
        if (abstractC21899Bc3 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21899Bc3.f71366X.setOnClickListener(new ViewOnClickListenerC7433c(this, 0));
    }

    /* JADX INFO: renamed from: Wa.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC8251a.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SharePlaySessionManagerEpoxyController f25176a;

        public b(SharePlaySessionManagerEpoxyController sharePlaySessionManagerEpoxyController) {
            this.f25176a = sharePlaySessionManagerEpoxyController;
        }

        @Override // p527Z9.InterfaceC8251a.a
        /* JADX INFO: renamed from: b */
        public final void mo9879b(C24676a[] localParticipants, C24676a[] remoteParticipants) {
            C19981l.m26525g(localParticipants, "localParticipants");
            C19981l.m26525g(remoteParticipants, "remoteParticipants");
            this.f25176a.setData(remoteParticipants);
        }

        @Override // p527Z9.InterfaceC8251a.a
        /* JADX INFO: renamed from: a */
        public final void mo9878a() {
        }
    }
}
