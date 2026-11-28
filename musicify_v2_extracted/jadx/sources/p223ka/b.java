package p223ka;

import F7.m;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.Recommendation;
import kotlin.jvm.internal.l;
import p338q8.AbstractC6181wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Boolean f62647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Recommendation f62648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f62649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f62650d;

    public /* synthetic */ b(Boolean bool, Recommendation recommendation, boolean z10, m mVar) {
        this.f62647a = bool;
        this.f62648b = recommendation;
        this.f62649c = z10;
        this.f62650d = mVar;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC6181wa abstractC6181wa = viewDataBinding instanceof AbstractC6181wa ? (AbstractC6181wa) viewDataBinding : null;
        if (abstractC6181wa != null) {
            View view = abstractC6181wa.f73781X.f30564d;
            final m mVar = this.f62650d;
            final boolean z10 = this.f62649c;
            view.setOnClickListener(new View.OnClickListener() { // from class: ka.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    if (z10) {
                        mVar.invoke();
                    }
                }
            });
            boolean zC = l.c(this.f62647a, Boolean.TRUE);
            View view2 = abstractC6181wa.f30564d;
            if (!zC) {
                view2.setTag(R.id.media_entity_id, null);
                return;
            }
            view2.setTag(R.id.media_entity_id, "seeAll" + this.f62648b.getId());
        }
    }
}
