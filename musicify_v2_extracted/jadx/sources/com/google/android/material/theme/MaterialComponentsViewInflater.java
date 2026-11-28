package com.google.android.material.theme;

import Gf.v;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.google.android.material.button.MaterialButton;
import p166hf.a;
import p212k.t;
import p330q.A;
import p330q.C5724c;
import p330q.C5726e;
import p330q.C5727f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialComponentsViewInflater extends t {
    @Override // p212k.t
    public final C5724c a(Context context, AttributeSet attributeSet) {
        return new v(context, attributeSet);
    }

    @Override // p212k.t
    public final C5726e b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // p212k.t
    public final C5727f c(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // p212k.t
    public final AppCompatRadioButton d(Context context, AttributeSet attributeSet) {
        return new p461wf.a(context, attributeSet);
    }

    @Override // p212k.t
    public final A e(Context context, AttributeSet attributeSet) {
        return new Hf.a(context, attributeSet);
    }
}
