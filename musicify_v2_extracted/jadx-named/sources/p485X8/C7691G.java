package p485X8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22609qf;

/* JADX INFO: renamed from: X8.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7691G implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7735m0 f26252a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f26253b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f26254c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaEntity[] f26255d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C11950t0 f26256e;

    public /* synthetic */ C7691G(C7735m0 c7735m0, MediaEntity mediaEntity, String str, MediaEntity[] mediaEntityArr, C11950t0 c11950t0) {
        this.f26252a = c7735m0;
        this.f26253b = mediaEntity;
        this.f26254c = str;
        this.f26255d = mediaEntityArr;
        this.f26256e = c11950t0;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        ViewDataBinding viewDataBinding = ((AbstractC10432l.a) obj).f38088a;
        AbstractC22609qf abstractC22609qf = viewDataBinding instanceof AbstractC22609qf ? (AbstractC22609qf) viewDataBinding : null;
        if (abstractC22609qf != null) {
            String strValueOf = String.valueOf(327);
            View view = abstractC22609qf.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            MediaEntity mediaEntity = this.f26253b;
            MediaEntity[] mediaEntityArr = this.f26255d;
            C11950t0 c11950t0 = this.f26256e;
            C7735m0 c7735m0 = this.f26252a;
            c7735m0.getClass();
            view.setOnClickListener(new ViewOnClickListenerC7694J(strValueOf, mediaEntityArr, mediaEntity, c11950t0, i10, this.f26254c, c7735m0, null));
            view.setOnLongClickListener(new ViewOnLongClickListenerC7695K(i10, c11950t0, mediaEntity));
        }
    }
}
