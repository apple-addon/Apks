package p337q7;

import android.view.View;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.D;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends D<a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f69505k = "";

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f69506a;

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(View itemView) {
            l.g(itemView, "itemView");
            this.f69506a = itemView;
        }
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: C */
    public final void i(AbstractC3243u abstractC3243u) {
        a holder = (a) abstractC3243u;
        l.g(holder, "holder");
        View view = holder.f69506a;
        l.e(view, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) view).setText(this.f69505k);
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void i(Object obj) {
        a holder = (a) obj;
        l.g(holder, "holder");
        View view = holder.f69506a;
        l.e(view, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) view).setText(this.f69505k);
    }
}
