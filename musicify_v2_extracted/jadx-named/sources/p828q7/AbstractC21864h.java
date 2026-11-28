package p828q7;

import android.view.View;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC10382D;
import com.airbnb.epoxy.AbstractC10467u;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: q7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21864h extends AbstractC10382D<a> {

    /* JADX INFO: renamed from: k */
    public final String f71213k = "";

    /* JADX INFO: renamed from: q7.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC10467u {

        /* JADX INFO: renamed from: a */
        public View f71214a;

        @Override // com.airbnb.epoxy.AbstractC10467u
        /* JADX INFO: renamed from: a */
        public final void mo2335a(View itemView) {
            C19981l.m26525g(itemView, "itemView");
            this.f71214a = itemView;
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: C */
    public final void mo2334i(AbstractC10467u abstractC10467u) {
        a holder = (a) abstractC10467u;
        C19981l.m26525g(holder, "holder");
        View view = holder.f71214a;
        C19981l.m26523e(view, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) view).setText(this.f71213k);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: i */
    public final void mo2334i(Object obj) {
        a holder = (a) obj;
        C19981l.m26525g(holder, "holder");
        View view = holder.f71214a;
        C19981l.m26523e(view, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) view).setText(this.f71213k);
    }
}
