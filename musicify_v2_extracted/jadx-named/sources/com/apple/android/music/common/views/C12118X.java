package com.apple.android.music.common.views;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22546n3;

/* JADX INFO: renamed from: com.apple.android.music.common.views.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12118X extends RecyclerView.AbstractC9405f<a> {

    /* JADX INFO: renamed from: d */
    public final EmojiKeyboardViewModel f43744d;

    /* JADX INFO: renamed from: e */
    public List<Emoji> f43745e;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public final AbstractC22546n3 f43746u;

        public a(AbstractC22546n3 abstractC22546n3) {
            super(abstractC22546n3.f31017d);
            this.f43746u = abstractC22546n3;
        }
    }

    public C12118X(EmojiKeyboardViewModel emojiViewModel) {
        C19981l.m26525g(emojiViewModel, "emojiViewModel");
        this.f43744d = emojiViewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        List<Emoji> list = this.f43745e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, final int i10) {
        String emojiInUnicode;
        Emoji emoji;
        a aVar = (a) abstractC9399D;
        List<Emoji> list = this.f43745e;
        if (list == null || (emoji = list.get(i10)) == null || (emojiInUnicode = emoji.getEmojiInUnicode()) == null) {
            emojiInUnicode = "emp";
        }
        AbstractC22546n3 abstractC22546n3 = aVar.f43746u;
        abstractC22546n3.mo28990o0(emojiInUnicode);
        abstractC22546n3.mo28991p0(Boolean.FALSE);
        abstractC22546n3.f31017d.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.views.W
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Emoji emoji2;
                C12118X c12118x = this.f43742a;
                List<Emoji> list2 = c12118x.f43745e;
                String emojiInUnicode2 = (list2 == null || (emoji2 = list2.get(i10)) == null) ? null : emoji2.getEmojiInUnicode();
                if (emojiInUnicode2 != null) {
                    c12118x.f43744d.updateEmojiKeySelected(emojiInUnicode2);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(LayoutInflater.from(viewGroup.getContext()), R.layout.emoji_key, viewGroup, false, C8878g.f31039b);
        C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
        return new a((AbstractC22546n3) viewDataBindingM11715d);
    }
}
