package com.apple.android.music.common.fragment;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15566i1;
import com.google.android.material.internal.NavigationMenuItemView;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p295O1.C4303q;
import p568bc.C9922g;
import p568bc.C9939x;
import p656g8.C18688a;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11898p extends RecyclerView.AbstractC9407h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f42777a;

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerView f42778a;

        public a(RecyclerView recyclerView, RecyclerView recyclerView2) {
            this.f42778a = recyclerView2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = this.f42778a;
            int childCount = recyclerView.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = recyclerView.getChildAt(i10);
                Objects.toString(childAt);
                if (childAt instanceof NavigationMenuItemView) {
                    TextView textView = (TextView) ((NavigationMenuItemView) childAt).findViewById(R.id.design_menu_item_text);
                    C18688a c18688a = ((C9922g) C9939x.f36419a.invoke(Boolean.FALSE)).f36258l;
                    C19981l.m26522d(textView);
                    C15566i1.m19449q(textView, null, c18688a, false, 10);
                } else if (childAt instanceof TextView) {
                    TextView textView2 = (TextView) childAt;
                    C15566i1.m19449q(textView2, null, new C18688a(C4303q.m6517p(4294967296L, C15557f1.m19399c(textView2.getTextSize(), textView2.getContext())), R.font.medium, 28, 0L), false, 10);
                }
            }
        }
    }

    public C11898p(RecyclerView recyclerView) {
        this.f42777a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: a */
    public final void mo206a() {
        RecyclerView recyclerView = this.f42777a;
        ViewTreeObserverOnPreDrawListenerC24898t.m31047a(recyclerView, new a(recyclerView, recyclerView));
    }
}
