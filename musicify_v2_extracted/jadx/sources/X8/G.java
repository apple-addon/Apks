package X8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p338q8.AbstractC6085qf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f25903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f25904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f25905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaEntity[] f25906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f25907e;

    public /* synthetic */ G(m0 m0Var, MediaEntity mediaEntity, String str, MediaEntity[] mediaEntityArr, C3492t0 c3492t0) {
        this.f25903a = m0Var;
        this.f25904b = mediaEntity;
        this.f25905c = str;
        this.f25906d = mediaEntityArr;
        this.f25907e = c3492t0;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        ViewDataBinding viewDataBinding = ((AbstractC3235l.a) obj).f37500a;
        AbstractC6085qf abstractC6085qf = viewDataBinding instanceof AbstractC6085qf ? (AbstractC6085qf) viewDataBinding : null;
        if (abstractC6085qf != null) {
            String strValueOf = String.valueOf(327);
            View view = abstractC6085qf.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
            MediaEntity mediaEntity = this.f25904b;
            MediaEntity[] mediaEntityArr = this.f25906d;
            C3492t0 c3492t0 = this.f25907e;
            m0 m0Var = this.f25903a;
            m0Var.getClass();
            view.setOnClickListener(new J(strValueOf, mediaEntityArr, mediaEntity, c3492t0, i10, this.f25905c, m0Var, null));
            view.setOnLongClickListener(new K(i10, c3492t0, mediaEntity));
        }
    }
}
