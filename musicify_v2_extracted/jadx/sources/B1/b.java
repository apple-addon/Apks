package B1;

import Sb.C4;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f777b;

    public b(CharSequence charSequence, TextPaint textPaint) {
        this.f776a = charSequence;
        this.f777b = textPaint;
    }

    @Override // B1.c
    public int a(int i10) {
        CharSequence charSequence = (CharSequence) this.f776a;
        int textRunCursor = ((TextPaint) this.f777b).getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 0);
        if (textRunCursor != -1) {
            if (((TextPaint) this.f777b).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 0) != -1) {
                return textRunCursor;
            }
        }
        return -1;
    }

    @Override // B1.c
    public int b(int i10) {
        CharSequence charSequence = (CharSequence) this.f776a;
        return ((TextPaint) this.f777b).getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 2);
    }

    @Override // B1.c
    public int c(int i10) {
        CharSequence charSequence = (CharSequence) this.f776a;
        return ((TextPaint) this.f777b).getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 0);
    }

    @Override // B1.c
    public int d(int i10) {
        CharSequence charSequence = (CharSequence) this.f776a;
        int textRunCursor = ((TextPaint) this.f777b).getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 2);
        if (textRunCursor != -1) {
            if (((TextPaint) this.f777b).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 2) != -1) {
                return textRunCursor;
            }
        }
        return -1;
    }

    public void e(C4 c10, float f10) {
        ArrayList arrayList = (ArrayList) this.f776a;
        arrayList.add(c10);
        if (((float[]) this.f777b).length < arrayList.size()) {
            float[] fArrCopyOf = Arrays.copyOf((float[]) this.f777b, arrayList.size() + 2);
            l.f(fArrCopyOf, "copyOf(...)");
            this.f777b = fArrCopyOf;
        }
        ((float[]) this.f777b)[arrayList.size() - 1] = f10;
    }

    public b() {
        this.f776a = new ArrayList();
        float[] fArr = new float[5];
        for (int i10 = 0; i10 < 5; i10++) {
            fArr[i10] = Float.NaN;
        }
        this.f777b = fArr;
    }
}
