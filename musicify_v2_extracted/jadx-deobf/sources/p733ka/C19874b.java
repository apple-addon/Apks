package p733ka;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.Recommendation;
import kotlin.jvm.internal.C19981l;
import p116F7.C1330m;
import p829q8.AbstractC22706wa;

/* JADX INFO: renamed from: ka.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19874b implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Boolean f64262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Recommendation f64263b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f64264c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1330m f64265d;

    public /* synthetic */ C19874b(Boolean bool, Recommendation recommendation, boolean z10, C1330m c1330m) {
        this.f64262a = bool;
        this.f64263b = recommendation;
        this.f64264c = z10;
        this.f64265d = c1330m;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22706wa abstractC22706wa = viewDataBinding instanceof AbstractC22706wa ? (AbstractC22706wa) viewDataBinding : null;
        if (abstractC22706wa != null) {
            View view = abstractC22706wa.f75489X.f31017d;
            final C1330m c1330m = this.f64265d;
            final boolean z10 = this.f64264c;
            view.setOnClickListener(new View.OnClickListener() { // from class: ka.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    if (z10) {
                        c1330m.invoke();
                    }
                }
            });
            boolean zM26521c = C19981l.m26521c(this.f64262a, Boolean.TRUE);
            View view2 = abstractC22706wa.f31017d;
            if (!zM26521c) {
                view2.setTag(R.id.media_entity_id, null);
                return;
            }
            view2.setTag(R.id.media_entity_id, "seeAll" + this.f64263b.getId());
        }
    }
}
