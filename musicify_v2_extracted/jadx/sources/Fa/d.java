package Fa;

import Gj.A;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.D;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.Search2Hint;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends D<a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Search2Hint f4160k;
    public String l = "";

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f4161a;

        public a() {
            throw null;
        }

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(View itemView) {
            kotlin.jvm.internal.l.g(itemView, "itemView");
            TextView textView = (TextView) itemView.findViewById(R.id.list_title);
            kotlin.jvm.internal.l.g(textView, "<set-?>");
            this.f4161a = textView;
        }
    }

    public d(Search2Hint search2Hint) {
        this.f4160k = search2Hint;
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void i(a holder) {
        kotlin.jvm.internal.l.g(holder, "holder");
        TextView textView = holder.f4161a;
        if (textView == null) {
            kotlin.jvm.internal.l.m("title");
            throw null;
        }
        if (textView == null) {
            kotlin.jvm.internal.l.m("title");
            throw null;
        }
        Context context = textView.getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        SpannableString spannableString = new SpannableString(this.f4160k.getDisplayTerm());
        K(context, spannableString);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    public final void K(Context context, SpannableString spannableString) {
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(context.getColor(R.color.secondary_label_color));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(context.getColor(R.color.label_color));
        String string = spannableString.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        int iO = A.O(string, this.l, 0, false, 6);
        int length = this.l.length() + iO;
        if (iO <= -1 || length > string.length()) {
            return;
        }
        spannableString.setSpan(foregroundColorSpan, 0, iO, 33);
        spannableString.setSpan(foregroundColorSpan2, iO, length, 33);
        spannableString.setSpan(foregroundColorSpan, length, string.length(), 33);
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final void u(a holder) {
        kotlin.jvm.internal.l.g(holder, "holder");
        TextView textView = holder.f4161a;
        if (textView == null) {
            kotlin.jvm.internal.l.m("title");
            throw null;
        }
        if (textView == null) {
            kotlin.jvm.internal.l.m("title");
            throw null;
        }
        Context context = textView.getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        SpannableString spannableString = new SpannableString(this.f4160k.getDisplayTerm());
        K(context, spannableString);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.search_list_hint;
    }
}
