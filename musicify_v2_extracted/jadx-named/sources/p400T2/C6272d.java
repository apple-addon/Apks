package p400T2;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.C8975c;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: T2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6272d implements InputFilter {

    /* JADX INFO: renamed from: a */
    public final TextView f21060a;

    /* JADX INFO: renamed from: b */
    public a f21061b;

    /* JADX INFO: renamed from: T2.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C8975c.e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final WeakReference f21062a;

        /* JADX INFO: renamed from: b */
        public final WeakReference f21063b;

        public a(TextView textView, C6272d c6272d) {
            this.f21062a = new WeakReference(textView);
            this.f21063b = new WeakReference(c6272d);
        }

        @Override // androidx.emoji2.text.C8975c.e
        /* JADX INFO: renamed from: b */
        public final void mo3119b() {
            Handler handler;
            TextView textView = (TextView) this.f21062a.get();
            if (textView == null || (handler = textView.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            InputFilter[] filters;
            int length;
            TextView textView = (TextView) this.f21062a.get();
            InputFilter inputFilter = (InputFilter) this.f21063b.get();
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    if (textView.isAttachedToWindow()) {
                        CharSequence text = textView.getText();
                        C8975c c8975cM12121a = C8975c.m12121a();
                        if (text == null) {
                            length = 0;
                        } else {
                            c8975cM12121a.getClass();
                            length = text.length();
                        }
                        CharSequence charSequenceM12127g = c8975cM12121a.m12127g(0, length, 0, text);
                        if (text == charSequenceM12127g) {
                            return;
                        }
                        int selectionStart = Selection.getSelectionStart(charSequenceM12127g);
                        int selectionEnd = Selection.getSelectionEnd(charSequenceM12127g);
                        textView.setText(charSequenceM12127g);
                        if (charSequenceM12127g instanceof Spannable) {
                            Spannable spannable = (Spannable) charSequenceM12127g;
                            if (selectionStart >= 0 && selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else if (selectionStart >= 0) {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            } else {
                                if (selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public C6272d(TextView textView) {
        this.f21060a = textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r1 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        TextView textView = this.f21060a;
        if (!textView.isInEditMode()) {
            int iM12124c = C8975c.m12121a().m12124c();
            if (iM12124c != 0) {
                if (iM12124c == 1) {
                    if ((i13 != 0 || i12 != 0 || spanned.length() != 0 || charSequence != textView.getText()) && charSequence != null) {
                        if (i10 != 0 || i11 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i10, i11);
                        }
                        return C8975c.m12121a().m12127g(0, charSequence.length(), 0, charSequence);
                    }
                }
            }
            C8975c c8975cM12121a = C8975c.m12121a();
            if (this.f21061b == null) {
                this.f21061b = new a(textView, this);
            }
            c8975cM12121a.m12128h(this.f21061b);
            return charSequence;
        }
        return charSequence;
    }
}
