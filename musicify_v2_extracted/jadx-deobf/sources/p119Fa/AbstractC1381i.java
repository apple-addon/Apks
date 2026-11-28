package p119Fa;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC10382D;
import com.airbnb.epoxy.AbstractC10467u;
import com.apple.android.music.R;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p160Ha.InterfaceC1911b;

/* JADX INFO: renamed from: Fa.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1381i extends AbstractC10382D<a> {

    /* JADX INFO: renamed from: k */
    public InterfaceC1911b f4192k;

    /* JADX INFO: renamed from: l */
    public boolean f4193l;

    /* JADX INFO: renamed from: x */
    public int f4194x;

    /* JADX INFO: renamed from: y */
    public Integer f4195y;

    /* JADX INFO: renamed from: Fa.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC10467u {

        /* JADX INFO: renamed from: a */
        public View f4196a;

        /* JADX INFO: renamed from: b */
        public TextView f4197b;

        /* JADX INFO: renamed from: c */
        public TextView f4198c;

        /* JADX INFO: renamed from: d */
        public View f4199d;

        public a() {
            throw null;
        }

        @Override // com.airbnb.epoxy.AbstractC10467u
        /* JADX INFO: renamed from: a */
        public final void mo2335a(View itemView) {
            C19981l.m26525g(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.divider);
            C19981l.m26525g(viewFindViewById, "<set-?>");
            this.f4196a = viewFindViewById;
            TextView textView = (TextView) itemView.findViewById(R.id.header_main_title_textview);
            C19981l.m26525g(textView, "<set-?>");
            this.f4197b = textView;
            TextView textView2 = (TextView) itemView.findViewById(R.id.header_see_all_textview);
            C19981l.m26525g(textView2, "<set-?>");
            this.f4198c = textView2;
            this.f4199d = itemView;
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(a holder) {
        C19981l.m26525g(holder, "holder");
        View view = holder.f4196a;
        if (view == null) {
            C19981l.m26531m("topDivider");
            throw null;
        }
        view.setVisibility(8);
        TextView textView = holder.f4197b;
        if (textView == null) {
            C19981l.m26531m("title");
            throw null;
        }
        textView.setText(this.f4194x);
        TextView textView2 = holder.f4198c;
        if (textView2 == null) {
            C19981l.m26531m("clearAll");
            throw null;
        }
        textView2.setText(R.string.search_clear_recent);
        TextView textView3 = holder.f4198c;
        if (textView3 == null) {
            C19981l.m26531m("clearAll");
            throw null;
        }
        textView3.setVisibility(this.f4193l ? 0 : 8);
        TextView textView4 = holder.f4198c;
        if (textView4 == null) {
            C19981l.m26531m("clearAll");
            throw null;
        }
        textView4.setOnClickListener(new View.OnClickListener() { // from class: Fa.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                InterfaceC1911b interfaceC1911b = this.f4191a.f4192k;
                if (interfaceC1911b != null) {
                    interfaceC1911b.mo3209j0();
                }
            }
        });
        View view2 = holder.f4199d;
        if (view2 == null) {
            C19981l.m26531m("root");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Integer num = this.f4195y;
        if (num != null) {
            int iIntValue = num.intValue();
            marginLayoutParams.setMarginStart(iIntValue);
            marginLayoutParams.setMarginEnd(iIntValue);
        } else {
            View view3 = holder.f4199d;
            if (view3 == null) {
                C19981l.m26531m("root");
                throw null;
            }
            marginLayoutParams.setMarginStart(view3.getResources().getDimensionPixelSize(R.dimen.endMargin));
            View view4 = holder.f4199d;
            if (view4 == null) {
                C19981l.m26531m("root");
                throw null;
            }
            marginLayoutParams.setMarginEnd(view4.getResources().getDimensionPixelSize(R.dimen.endMargin));
        }
        view2.setLayoutParams(marginLayoutParams);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: g */
    public final void mo2375g(AbstractC10467u abstractC10467u, List payloads) {
        a holder = (a) abstractC10467u;
        C19981l.m26525g(holder, "holder");
        C19981l.m26525g(payloads, "payloads");
        mo2334i(holder);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: j */
    public final void mo2376j(List payloads, Object obj) {
        a holder = (a) obj;
        C19981l.m26525g(holder, "holder");
        C19981l.m26525g(payloads, "payloads");
        mo2334i(holder);
    }
}
