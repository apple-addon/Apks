package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.google.android.material.button.MaterialButton;
import p145Gf.C1694v;
import p165Hf.C1966a;
import p676hf.C18958a;
import p722k.C19625t;
import p821q.C21673A;
import p821q.C21702c;
import p821q.C21706e;
import p821q.C21708f;
import wf.C24696a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialComponentsViewInflater extends C19625t {
    @Override // p722k.C19625t
    /* JADX INFO: renamed from: a */
    public final C21702c mo22577a(Context context, AttributeSet attributeSet) {
        return new C1694v(context, attributeSet);
    }

    @Override // p722k.C19625t
    /* JADX INFO: renamed from: b */
    public final C21706e mo22578b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // p722k.C19625t
    /* JADX INFO: renamed from: c */
    public final C21708f mo22579c(Context context, AttributeSet attributeSet) {
        return new C18958a(context, attributeSet);
    }

    @Override // p722k.C19625t
    /* JADX INFO: renamed from: d */
    public final AppCompatRadioButton mo22580d(Context context, AttributeSet attributeSet) {
        return new C24696a(context, attributeSet);
    }

    @Override // p722k.C19625t
    /* JADX INFO: renamed from: e */
    public final C21673A mo22581e(Context context, AttributeSet attributeSet) {
        return new C1966a(context, attributeSet);
    }
}
