package ya;

import X8.ViewOnClickListenerC2729m;
import X8.ViewOnLongClickListenerC2730n;
import android.view.View;
import android.widget.CompoundButton;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.T0;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.J;
import p338q8.AbstractC5845cc;
import p338q8.AbstractC6219ye;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements b0<T0, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f85175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f85176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f85177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f85178d;

    public r(C3492t0 c3492t0, MediaEntity mediaEntity, String str, t tVar) {
        this.f85175a = tVar;
        this.f85176b = mediaEntity;
        this.f85177c = c3492t0;
        this.f85178d = str;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
        View view;
        SwipingTrackActionButton swipingTrackActionButton;
        View view2;
        CustomCheckBox customCheckBox;
        View view3;
        AbstractC3235l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
        AbstractC5845cc abstractC5845cc = viewDataBinding instanceof AbstractC5845cc ? (AbstractC5845cc) viewDataBinding : null;
        if (abstractC5845cc != null) {
            final t tVar = this.f85175a;
            final int iB = tVar.b(i10);
            AbstractC6219ye abstractC6219ye = abstractC5845cc.f72022X;
            if (abstractC6219ye == null || (view3 = abstractC6219ye.f30564d) == null) {
                View view4 = abstractC5845cc.f30564d;
                kotlin.jvm.internal.l.f(view4, "getRoot(...)");
                view = view4;
            } else {
                view = view3;
            }
            final MediaEntity mediaEntity = this.f85176b;
            final C3492t0 c3492t0 = this.f85177c;
            String str = this.f85178d;
            view.setOnClickListener(new ViewOnClickListenerC2729m(c3492t0, mediaEntity, iB, str));
            view.setOnLongClickListener(new ViewOnLongClickListenerC2730n(c3492t0, mediaEntity, iB, str, 1));
            if (abstractC6219ye == null || (swipingTrackActionButton = abstractC6219ye.f73978g0) == null) {
                swipingTrackActionButton = abstractC5845cc.f72033i0;
            }
            if (swipingTrackActionButton != null) {
                swipingTrackActionButton.setMediaEntity(mediaEntity);
            }
            if (abstractC6219ye == null || (view2 = abstractC6219ye.f73974c0) == null) {
                view2 = abstractC5845cc.f72028d0;
            }
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: ya.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        MediaEntity mediaEntity2 = mediaEntity;
                        mediaEntity2.getTitle();
                        mediaEntity2.getId();
                        mediaEntity2.getPersistentId();
                        kotlin.jvm.internal.l.d(view5);
                        c3492t0.q(mediaEntity2, view5, iB, null);
                    }
                });
            }
            if (abstractC6219ye == null || (customCheckBox = abstractC6219ye.f73975d0) == null) {
                customCheckBox = abstractC5845cc.f72030f0;
            }
            if (customCheckBox != null) {
                customCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ya.q
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton v9, boolean z10) {
                        kotlin.jvm.internal.l.g(v9, "v");
                        t tVar2 = tVar;
                        LinkedHashSet linkedHashSet = tVar2.f85186n;
                        MediaEntity mediaEntity2 = mediaEntity;
                        J9.a aVar3 = tVar2.f85185m;
                        if (!z10) {
                            if (aVar3 != null) {
                                aVar3.n(mediaEntity2, null);
                            }
                            J.a(linkedHashSet).remove(mediaEntity2.getId());
                            return;
                        }
                        if (aVar3 != null) {
                            J9.a.e(aVar3, mediaEntity2, null, 0, 14);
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
