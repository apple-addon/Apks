package Fa;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.D;
import com.apple.android.music.R;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i extends D<a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Ha.b f4175k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4176x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f4177y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f4178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f4179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TextView f4180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View f4181d;

        public a() {
            throw null;
        }

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(View itemView) {
            kotlin.jvm.internal.l.g(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.divider);
            kotlin.jvm.internal.l.g(viewFindViewById, "<set-?>");
            this.f4178a = viewFindViewById;
            TextView textView = (TextView) itemView.findViewById(R.id.header_main_title_textview);
            kotlin.jvm.internal.l.g(textView, "<set-?>");
            this.f4179b = textView;
            TextView textView2 = (TextView) itemView.findViewById(R.id.header_see_all_textview);
            kotlin.jvm.internal.l.g(textView2, "<set-?>");
            this.f4180c = textView2;
            this.f4181d = itemView;
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void i(a holder) {
        kotlin.jvm.internal.l.g(holder, "holder");
        View view = holder.f4178a;
        if (view == null) {
            kotlin.jvm.internal.l.m("topDivider");
            throw null;
        }
        view.setVisibility(8);
        TextView textView = holder.f4179b;
        if (textView == null) {
            kotlin.jvm.internal.l.m("title");
            throw null;
        }
        textView.setText(this.f4176x);
        TextView textView2 = holder.f4180c;
        if (textView2 == null) {
            kotlin.jvm.internal.l.m("clearAll");
            throw null;
        }
        textView2.setText(R.string.search_clear_recent);
        TextView textView3 = holder.f4180c;
        if (textView3 == null) {
            kotlin.jvm.internal.l.m("clearAll");
            throw null;
        }
        textView3.setVisibility(this.l ? 0 : 8);
        TextView textView4 = holder.f4180c;
        if (textView4 == null) {
            kotlin.jvm.internal.l.m("clearAll");
            throw null;
        }
        textView4.setOnClickListener(new View.OnClickListener() { // from class: Fa.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Ha.b bVar = this.f4174a.f4175k;
                if (bVar != null) {
                    bVar.j0();
                }
            }
        });
        View view2 = holder.f4181d;
        if (view2 == null) {
            kotlin.jvm.internal.l.m("root");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Integer num = this.f4177y;
        if (num != null) {
            int iIntValue = num.intValue();
            marginLayoutParams.setMarginStart(iIntValue);
            marginLayoutParams.setMarginEnd(iIntValue);
        } else {
            View view3 = holder.f4181d;
            if (view3 == null) {
                kotlin.jvm.internal.l.m("root");
                throw null;
            }
            marginLayoutParams.setMarginStart(view3.getResources().getDimensionPixelSize(R.dimen.endMargin));
            View view4 = holder.f4181d;
            if (view4 == null) {
                kotlin.jvm.internal.l.m("root");
                throw null;
            }
            marginLayoutParams.setMarginEnd(view4.getResources().getDimensionPixelSize(R.dimen.endMargin));
        }
        view2.setLayoutParams(marginLayoutParams);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void g(AbstractC3243u abstractC3243u, List payloads) {
        a holder = (a) abstractC3243u;
        kotlin.jvm.internal.l.g(holder, "holder");
        kotlin.jvm.internal.l.g(payloads, "payloads");
        i(holder);
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void j(List payloads, Object obj) {
        a holder = (a) obj;
        kotlin.jvm.internal.l.g(holder, "holder");
        kotlin.jvm.internal.l.g(payloads, "payloads");
        i(holder);
    }
}
