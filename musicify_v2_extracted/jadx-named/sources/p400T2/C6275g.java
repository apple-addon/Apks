package p400T2;

import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.C8975c;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: T2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6275g implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final EditText f21071a;

    /* JADX INFO: renamed from: b */
    public a f21072b;

    /* JADX INFO: renamed from: c */
    public boolean f21073c = true;

    /* JADX INFO: renamed from: T2.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C8975c.e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final WeakReference f21074a;

        public a(EditText editText) {
            this.f21074a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.C8975c.e
        /* JADX INFO: renamed from: b */
        public final void mo3119b() {
            Handler handler;
            EditText editText = (EditText) this.f21074a.get();
            if (editText == null || (handler = editText.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            C6275g.m8614a((EditText) this.f21074a.get(), 1);
        }
    }

    public C6275g(EditText editText) {
        this.f21071a = editText;
    }

    /* JADX INFO: renamed from: a */
    public static void m8614a(EditText editText, int i10) {
        int length;
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C8975c c8975cM12121a = C8975c.m12121a();
            if (editableText == null) {
                length = 0;
            } else {
                c8975cM12121a.getClass();
                length = editableText.length();
            }
            c8975cM12121a.m12127g(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        EditText editText = this.f21071a;
        if (!editText.isInEditMode() && this.f21073c && C8975c.m12122d() && i11 <= i12 && (charSequence instanceof Spannable)) {
            int iM12124c = C8975c.m12121a().m12124c();
            if (iM12124c != 0) {
                if (iM12124c == 1) {
                    C8975c.m12121a().m12127g(i10, i12 + i10, 0, (Spannable) charSequence);
                    return;
                } else if (iM12124c != 3) {
                    return;
                }
            }
            C8975c c8975cM12121a = C8975c.m12121a();
            if (this.f21072b == null) {
                this.f21072b = new a(editText);
            }
            c8975cM12121a.m12128h(this.f21072b);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
