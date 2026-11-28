package p485X8;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C15359u1;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import kotlin.Unit;
import p000A.C0001b;
import p829q8.AbstractC22054Ke;

/* JADX INFO: renamed from: X8.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7703T implements InterfaceC10411b0<C15359u1, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f26300a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7735m0 f26301b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11950t0 f26302c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f26303d;

    public C7703T(MediaEntity mediaEntity, C7735m0 c7735m0, C11950t0 c11950t0, String str) {
        this.f26300a = mediaEntity;
        this.f26301b = c7735m0;
        this.f26302c = c11950t0;
        this.f26303d = str;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
        AbstractC10432l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
        AbstractC22054Ke abstractC22054Ke = viewDataBinding instanceof AbstractC22054Ke ? (AbstractC22054Ke) viewDataBinding : null;
        if (abstractC22054Ke != null) {
            final C11950t0 c11950t0 = this.f26302c;
            final MediaEntity mediaEntity = this.f26300a;
            final String str = this.f26303d;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X8.Q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Bundle bundleM2b = C0001b.m2b(view);
                    bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                    Unit unit = Unit.f64582a;
                    c11950t0.mo2719j(mediaEntity, view, i10, bundleM2b);
                }
            };
            View view = abstractC22054Ke.f31017d;
            view.setOnClickListener(onClickListener);
            view.setOnLongClickListener(new ViewOnLongClickListenerC7702S(c11950t0, mediaEntity, i10, 0));
            C13332c.m16932c(mediaEntity, abstractC22054Ke.f31017d, i10, "ShelfItem", mediaEntity.getId(), null, 96);
            this.f26301b.getClass();
            view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }
}
