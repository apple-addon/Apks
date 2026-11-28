package p973ya;

import android.view.View;
import android.widget.CompoundButton;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10594T0;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p201J9.InterfaceC2854a;
import p485X8.ViewOnClickListenerC7734m;
import p485X8.ViewOnLongClickListenerC7736n;
import p829q8.AbstractC22359cc;
import p829q8.AbstractC22744ye;

/* JADX INFO: renamed from: ya.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25366r implements InterfaceC10411b0<C10594T0, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25368t f87067a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f87068b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11950t0 f87069c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f87070d;

    public C25366r(C11950t0 c11950t0, MediaEntity mediaEntity, String str, C25368t c25368t) {
        this.f87067a = c25368t;
        this.f87068b = mediaEntity;
        this.f87069c = c11950t0;
        this.f87070d = str;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
        View view;
        SwipingTrackActionButton swipingTrackActionButton;
        View view2;
        CustomCheckBox customCheckBox;
        View view3;
        AbstractC10432l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
        AbstractC22359cc abstractC22359cc = viewDataBinding instanceof AbstractC22359cc ? (AbstractC22359cc) viewDataBinding : null;
        if (abstractC22359cc != null) {
            final C25368t c25368t = this.f87067a;
            final int iM31388b = c25368t.m31388b(i10);
            AbstractC22744ye abstractC22744ye = abstractC22359cc.f73730X;
            if (abstractC22744ye == null || (view3 = abstractC22744ye.f31017d) == null) {
                View view4 = abstractC22359cc.f31017d;
                C19981l.m26524f(view4, "getRoot(...)");
                view = view4;
            } else {
                view = view3;
            }
            final MediaEntity mediaEntity = this.f87068b;
            final C11950t0 c11950t0 = this.f87069c;
            String str = this.f87070d;
            view.setOnClickListener(new ViewOnClickListenerC7734m(c11950t0, mediaEntity, iM31388b, str));
            view.setOnLongClickListener(new ViewOnLongClickListenerC7736n(c11950t0, mediaEntity, iM31388b, str, 1));
            if (abstractC22744ye == null || (swipingTrackActionButton = abstractC22744ye.f75686g0) == null) {
                swipingTrackActionButton = abstractC22359cc.f73741i0;
            }
            if (swipingTrackActionButton != null) {
                swipingTrackActionButton.setMediaEntity(mediaEntity);
            }
            if (abstractC22744ye == null || (view2 = abstractC22744ye.f75682c0) == null) {
                view2 = abstractC22359cc.f73736d0;
            }
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: ya.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        MediaEntity mediaEntity2 = mediaEntity;
                        mediaEntity2.getTitle();
                        mediaEntity2.getId();
                        mediaEntity2.getPersistentId();
                        C19981l.m26522d(view5);
                        c11950t0.mo2721q(mediaEntity2, view5, iM31388b, null);
                    }
                });
            }
            if (abstractC22744ye == null || (customCheckBox = abstractC22744ye.f75683d0) == null) {
                customCheckBox = abstractC22359cc.f73738f0;
            }
            if (customCheckBox != null) {
                customCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ya.q
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton v9, boolean z10) {
                        C19981l.m26525g(v9, "v");
                        C25368t c25368t2 = c25368t;
                        LinkedHashSet linkedHashSet = c25368t2.f87079n;
                        MediaEntity mediaEntity2 = mediaEntity;
                        InterfaceC2854a interfaceC2854a = c25368t2.f87078m;
                        if (!z10) {
                            if (interfaceC2854a != null) {
                                interfaceC2854a.mo3689n(mediaEntity2, null);
                            }
                            C19968J.m26503a(linkedHashSet).remove(mediaEntity2.getId());
                            return;
                        }
                        if (interfaceC2854a != null) {
                            InterfaceC2854a.m4701e(interfaceC2854a, mediaEntity2, null, 0, 14);
                        }
                        String id2 = mediaEntity2.getId();
                        if (id2 != null) {
                            linkedHashSet.add(id2);
                        }
                    }
                });
            }
        }
    }
}
