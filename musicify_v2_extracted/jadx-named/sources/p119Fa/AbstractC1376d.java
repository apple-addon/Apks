package p119Fa;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC10382D;
import com.airbnb.epoxy.AbstractC10467u;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.Search2Hint;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;

/* JADX INFO: renamed from: Fa.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1376d extends AbstractC10382D<a> {

    /* JADX INFO: renamed from: k */
    public final Search2Hint f4176k;

    /* JADX INFO: renamed from: l */
    public String f4177l = "";

    /* JADX INFO: renamed from: Fa.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC10467u {

        /* JADX INFO: renamed from: a */
        public TextView f4178a;

        public a() {
            throw null;
        }

        @Override // com.airbnb.epoxy.AbstractC10467u
        /* JADX INFO: renamed from: a */
        public final void mo2335a(View itemView) {
            C19981l.m26525g(itemView, "itemView");
            TextView textView = (TextView) itemView.findViewById(R.id.list_title);
            C19981l.m26525g(textView, "<set-?>");
            this.f4178a = textView;
        }
    }

    public AbstractC1376d(Search2Hint search2Hint) {
        this.f4176k = search2Hint;
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(a holder) {
        C19981l.m26525g(holder, "holder");
        TextView textView = holder.f4178a;
        if (textView == null) {
            C19981l.m26531m("title");
            throw null;
        }
        if (textView == null) {
            C19981l.m26531m("title");
            throw null;
        }
        Context context = textView.getContext();
        C19981l.m26524f(context, "getContext(...)");
        SpannableString spannableString = new SpannableString(this.f4176k.getDisplayTerm());
        m2364K(context, spannableString);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    /* JADX INFO: renamed from: K */
    public final void m2364K(Context context, SpannableString spannableString) {
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(context.getColor(R.color.secondary_label_color));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(context.getColor(R.color.label_color));
        String string = spannableString.toString();
        C19981l.m26524f(string, "toString(...)");
        int iM2858O = C1708A.m2858O(string, this.f4177l, 0, false, 6);
        int length = this.f4177l.length() + iM2858O;
        if (iM2858O <= -1 || length > string.length()) {
            return;
        }
        spannableString.setSpan(foregroundColorSpan, 0, iM2858O, 33);
        spannableString.setSpan(foregroundColorSpan2, iM2858O, length, 33);
        spannableString.setSpan(foregroundColorSpan, length, string.length(), 33);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final void mo2366u(a holder) {
        C19981l.m26525g(holder, "holder");
        TextView textView = holder.f4178a;
        if (textView == null) {
            C19981l.m26531m("title");
            throw null;
        }
        if (textView == null) {
            C19981l.m26531m("title");
            throw null;
        }
        Context context = textView.getContext();
        C19981l.m26524f(context, "getContext(...)");
        SpannableString spannableString = new SpannableString(this.f4176k.getDisplayTerm());
        m2364K(context, spannableString);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.search_list_hint;
    }
}
