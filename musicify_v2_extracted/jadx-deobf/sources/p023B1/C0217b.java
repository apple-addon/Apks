package p023B1;

import android.text.TextPaint;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p389Sb.EnumC5841C4;

/* JADX INFO: renamed from: B1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0217b implements InterfaceC0218c {

    /* JADX INFO: renamed from: a */
    public final Object f753a;

    /* JADX INFO: renamed from: b */
    public Object f754b;

    public C0217b(CharSequence charSequence, TextPaint textPaint) {
        this.f753a = charSequence;
        this.f754b = textPaint;
    }

    @Override // p023B1.InterfaceC0218c
    /* JADX INFO: renamed from: a */
    public int mo424a(int i10) {
        CharSequence charSequence = (CharSequence) this.f753a;
        int textRunCursor = ((TextPaint) this.f754b).getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 0);
        if (textRunCursor != -1) {
            if (((TextPaint) this.f754b).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 0) != -1) {
                return textRunCursor;
            }
        }
        return -1;
    }

    @Override // p023B1.InterfaceC0218c
    /* JADX INFO: renamed from: b */
    public int mo425b(int i10) {
        CharSequence charSequence = (CharSequence) this.f753a;
        return ((TextPaint) this.f754b).getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 2);
    }

    @Override // p023B1.InterfaceC0218c
    /* JADX INFO: renamed from: c */
    public int mo426c(int i10) {
        CharSequence charSequence = (CharSequence) this.f753a;
        return ((TextPaint) this.f754b).getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 0);
    }

    @Override // p023B1.InterfaceC0218c
    /* JADX INFO: renamed from: d */
    public int mo427d(int i10) {
        CharSequence charSequence = (CharSequence) this.f753a;
        int textRunCursor = ((TextPaint) this.f754b).getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 2);
        if (textRunCursor != -1) {
            if (((TextPaint) this.f754b).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 2) != -1) {
                return textRunCursor;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public void m428e(EnumC5841C4 enumC5841C4, float f10) {
        ArrayList arrayList = (ArrayList) this.f753a;
        arrayList.add(enumC5841C4);
        if (((float[]) this.f754b).length < arrayList.size()) {
            float[] fArrCopyOf = Arrays.copyOf((float[]) this.f754b, arrayList.size() + 2);
            C19981l.m26524f(fArrCopyOf, "copyOf(...)");
            this.f754b = fArrCopyOf;
        }
        ((float[]) this.f754b)[arrayList.size() - 1] = f10;
    }

    public C0217b() {
        this.f753a = new ArrayList();
        float[] fArr = new float[5];
        for (int i10 = 0; i10 < 5; i10++) {
            fArr[i10] = Float.NaN;
        }
        this.f754b = fArr;
    }
}
