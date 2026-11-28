package Wa;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.databinding.g;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.player.X;
import com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController;
import com.apple.android.music.utils.f1;
import com.apple.android.music.utils.i1;
import com.google.android.exoplayer2.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p338q8.Bc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LWa/d;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends DialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f24836d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f24837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bc f24839c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ImageView f24841b;

        public a(ImageView imageView) {
            this.f24841b = imageView;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            d dVar = d.this;
            String str = dVar.f24838b;
            if (str == null) {
                l.m("url");
                throw null;
            }
            Log.w("d", "Remore Party join url ".concat(str));
            String str2 = dVar.f24838b;
            if (str2 == null) {
                l.m("url");
                throw null;
            }
            if (str2.length() == 0) {
                return;
            }
            String str3 = dVar.f24838b;
            if (str3 == null) {
                l.m("url");
                throw null;
            }
            this.f24841b.setImageBitmap(i1.u(view.getMeasuredWidth(), 0, str3));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        l.g(inflater, "inflater");
        Bc bc2 = (Bc) g.d(inflater, R.layout.shareplay_session_manager_fragment_layout, viewGroup, false, g.f30585b);
        this.f24839c = bc2;
        if (bc2 == null) {
            l.m("binding");
            throw null;
        }
        ImageView qrCode = bc2.f69661a0;
        l.f(qrCode, "qrCode");
        this.f24838b = X.a().b().e();
        if (!qrCode.isLaidOut() || qrCode.isLayoutRequested()) {
            qrCode.addOnLayoutChangeListener(new a(qrCode));
        } else {
            String str = this.f24838b;
            if (str == null) {
                l.m("url");
                throw null;
            }
            Log.w("d", "Remore Party join url ".concat(str));
            String str2 = this.f24838b;
            if (str2 == null) {
                l.m("url");
                throw null;
            }
            if (str2.length() != 0) {
                String str3 = this.f24838b;
                if (str3 == null) {
                    l.m("url");
                    throw null;
                }
                qrCode.setImageBitmap(i1.u(qrCode.getMeasuredWidth(), 0, str3));
            }
        }
        Bc bc3 = this.f24839c;
        if (bc3 != null) {
            return bc3.f30564d;
        }
        l.m("binding");
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        Z9.a aVarB = X.a().b();
        b bVar = this.f24837a;
        if (bVar != null) {
            if (aVarB != null) {
                aVarB.f(bVar);
            }
            this.f24837a = null;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(f1.j(getActivity()) ? -2 : -1, -1);
                window.setGravity(80);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.x = 0;
                attributes.y = 0;
                window.setAttributes(attributes);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        l.g(view, "view");
        super.onViewCreated(view, bundle);
        Bc bc2 = this.f24839c;
        if (bc2 == null) {
            l.m("binding");
            throw null;
        }
        EpoxyRecyclerView participantsRecyclerview = bc2.f69660Z;
        l.f(participantsRecyclerview, "participantsRecyclerview");
        requireContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.v1(1);
        Context contextRequireContext = requireContext();
        l.f(contextRequireContext, "requireContext(...)");
        SharePlaySessionManagerEpoxyController sharePlaySessionManagerEpoxyController = new SharePlaySessionManagerEpoxyController(contextRequireContext);
        participantsRecyclerview.setLayoutManager(linearLayoutManager);
        participantsRecyclerview.setController(sharePlaySessionManagerEpoxyController);
        Z9.a aVarB = X.a().b();
        if (this.f24837a == null) {
            b bVar = new b(sharePlaySessionManagerEpoxyController);
            this.f24837a = bVar;
            aVarB.a(bVar);
        }
        sharePlaySessionManagerEpoxyController.setData(aVarB.d());
        Bc bc3 = this.f24839c;
        if (bc3 == null) {
            l.m("binding");
            throw null;
        }
        bc3.f69662b0.setOnClickListener(new Wa.b(this, 0));
        Bc bc4 = this.f24839c;
        if (bc4 == null) {
            l.m("binding");
            throw null;
        }
        bc4.f69658X.setOnClickListener(new c(this, 0));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Z9.a.InterfaceC0318a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SharePlaySessionManagerEpoxyController f24842a;

        public b(SharePlaySessionManagerEpoxyController sharePlaySessionManagerEpoxyController) {
            this.f24842a = sharePlaySessionManagerEpoxyController;
        }

        @Override // Z9.a.InterfaceC0318a
        public final void b(p458wc.a[] localParticipants, p458wc.a[] remoteParticipants) {
            l.g(localParticipants, "localParticipants");
            l.g(remoteParticipants, "remoteParticipants");
            this.f24842a.setData(remoteParticipants);
        }

        @Override // Z9.a.InterfaceC0318a
        public final void a() {
        }
    }
}
