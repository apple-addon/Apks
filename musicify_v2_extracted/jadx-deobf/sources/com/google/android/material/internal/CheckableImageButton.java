package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import com.google.android.exoplayer2.C16311C;
import p132G2.AbstractC1485a;
import p821q.C21715m;
import p943x2.C24861E;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CheckableImageButton extends C21715m implements Checkable {

    /* JADX INFO: renamed from: g */
    public static final int[] f56347g = {R.attr.state_checked};

    /* JADX INFO: renamed from: d */
    public boolean f56348d;

    /* JADX INFO: renamed from: e */
    public boolean f56349e;

    /* JADX INFO: renamed from: f */
    public boolean f56350f;

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17633a extends C24879a {
        public C17633a() {
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: c */
        public final void mo11664c(View view, AccessibilityEvent accessibilityEvent) {
            super.mo11664c(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.f56348d);
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
            AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            CheckableImageButton checkableImageButton = CheckableImageButton.this;
            accessibilityNodeInfo.setCheckable(checkableImageButton.f56349e);
            accessibilityNodeInfo.setChecked(checkableImageButton.f56348d);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17634b extends AbstractC1485a {
        public static final Parcelable.Creator<C17634b> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public boolean f56352c;

        /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C17634b> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C17634b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C17634b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C17634b[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C17634b(parcel, null);
            }
        }

        public C17634b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f56352c = parcel.readInt() == 1;
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f56352c ? 1 : 0);
        }
    }

    public CheckableImageButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f56348d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        return this.f56348d ? View.mergeDrawableStates(super.onCreateDrawableState(i10 + 1), f56347g) : super.onCreateDrawableState(i10);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C17634b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C17634b c17634b = (C17634b) parcelable;
        super.onRestoreInstanceState(c17634b.f4562a);
        setChecked(c17634b.f56352c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C17634b c17634b = new C17634b(super.onSaveInstanceState());
        c17634b.f56352c = this.f56348d;
        return c17634b;
    }

    public void setCheckable(boolean z10) {
        if (this.f56349e != z10) {
            this.f56349e = z10;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.f56349e || this.f56348d == z10) {
            return;
        }
        this.f56348d = z10;
        refreshDrawableState();
        sendAccessibilityEvent(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
    }

    public void setPressable(boolean z10) {
        this.f56350f = z10;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        if (this.f56350f) {
            super.setPressed(z10);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f56348d);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.imageButtonStyle);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f56349e = true;
        this.f56350f = true;
        C24861E.m30926k(this, new C17633a());
    }
}
