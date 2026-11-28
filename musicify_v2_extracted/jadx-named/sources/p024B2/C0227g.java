package p024B2;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import java.util.Objects;
import p943x2.C24881c;
import p943x2.InterfaceC24896r;

/* JADX INFO: renamed from: B2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0227g implements InterfaceC24896r {
    @Override // p943x2.InterfaceC24896r
    /* JADX INFO: renamed from: a */
    public final C24881c mo473a(View view, C24881c c24881c) {
        CharSequence charSequenceCoerceToStyledText;
        if (Log.isLoggable("ReceiveContent", 3)) {
            Objects.toString(c24881c);
        }
        if (c24881c.f84691a.mo31035h() == 2) {
            return c24881c;
        }
        C24881c.e eVar = c24881c.f84691a;
        ClipData clipDataMo31033a = eVar.mo31033a();
        int iMo31032D = eVar.mo31032D();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z10 = false;
        for (int i10 = 0; i10 < clipDataMo31033a.getItemCount(); i10++) {
            ClipData.Item itemAt = clipDataMo31033a.getItemAt(i10);
            if ((iMo31032D & 1) != 0) {
                charSequenceCoerceToStyledText = itemAt.coerceToText(context);
                if (charSequenceCoerceToStyledText instanceof Spanned) {
                    charSequenceCoerceToStyledText = charSequenceCoerceToStyledText.toString();
                }
            } else {
                charSequenceCoerceToStyledText = itemAt.coerceToStyledText(context);
            }
            if (charSequenceCoerceToStyledText != null) {
                if (z10) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceCoerceToStyledText);
                } else {
                    int selectionStart = Selection.getSelectionStart(editable);
                    int selectionEnd = Selection.getSelectionEnd(editable);
                    int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                    int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
                    Selection.setSelection(editable, iMax2);
                    editable.replace(iMax, iMax2, charSequenceCoerceToStyledText);
                    z10 = true;
                }
            }
        }
        return null;
    }
}
