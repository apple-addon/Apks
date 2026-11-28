package com.apple.android.music.common.fragment;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.utils.f1;
import com.apple.android.music.utils.i1;
import com.google.android.material.internal.NavigationMenuItemView;
import java.util.Objects;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f41584a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f41585a;

        public a(RecyclerView recyclerView, RecyclerView recyclerView2) {
            this.f41585a = recyclerView2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = this.f41585a;
            int childCount = recyclerView.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = recyclerView.getChildAt(i10);
                Objects.toString(childAt);
                if (childAt instanceof NavigationMenuItemView) {
                    TextView textView = (TextView) ((NavigationMenuItemView) childAt).findViewById(R.id.design_menu_item_text);
                    p140g8.a aVar = ((p036bc.g) p036bc.x.f35864a.invoke(Boolean.FALSE)).l;
                    kotlin.jvm.internal.l.d(textView);
                    i1.q(textView, null, aVar, false, 10);
                } else if (childAt instanceof TextView) {
                    TextView textView2 = (TextView) childAt;
                    i1.q(textView2, null, new p140g8.a(O1.q.p(4294967296L, f1.c(textView2.getTextSize(), textView2.getContext())), R.font.medium, 28, 0L), false, 10);
                }
            }
        }
    }

    public p(RecyclerView recyclerView) {
        this.f41584a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @SuppressLint({"RestrictedApi"})
    public final void a() {
        RecyclerView recyclerView = this.f41584a;
        ViewTreeObserverOnPreDrawListenerC6775t.a(recyclerView, new a(recyclerView, recyclerView));
    }
}
