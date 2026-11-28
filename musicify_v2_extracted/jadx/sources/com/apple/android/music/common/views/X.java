package com.apple.android.music.common.views;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import java.util.List;
import p338q8.AbstractC6022n3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X extends RecyclerView.f<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EmojiKeyboardViewModel f42540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<Emoji> f42541e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final AbstractC6022n3 f42542u;

        public a(AbstractC6022n3 abstractC6022n3) {
            super(abstractC6022n3.f30564d);
            this.f42542u = abstractC6022n3;
        }
    }

    public X(EmojiKeyboardViewModel emojiViewModel) {
        kotlin.jvm.internal.l.g(emojiViewModel, "emojiViewModel");
        this.f42540d = emojiViewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        List<Emoji> list = this.f42541e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, final int i10) {
        String emojiInUnicode;
        Emoji emoji;
        a aVar = (a) d10;
        List<Emoji> list = this.f42541e;
        if (list == null || (emoji = list.get(i10)) == null || (emojiInUnicode = emoji.getEmojiInUnicode()) == null) {
            emojiInUnicode = "emp";
        }
        AbstractC6022n3 abstractC6022n3 = aVar.f42542u;
        abstractC6022n3.o0(emojiInUnicode);
        abstractC6022n3.p0(Boolean.FALSE);
        abstractC6022n3.f30564d.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.views.W
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Emoji emoji2;
                X x10 = this.f42538a;
                List<Emoji> list2 = x10.f42541e;
                String emojiInUnicode2 = (list2 == null || (emoji2 = list2.get(i10)) == null) ? null : emoji2.getEmojiInUnicode();
                if (emojiInUnicode2 != null) {
                    x10.f42540d.updateEmojiKeySelected(emojiInUnicode2);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(LayoutInflater.from(viewGroup.getContext()), R.layout.emoji_key, viewGroup, false, androidx.databinding.g.f30585b);
        kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
        return new a((AbstractC6022n3) viewDataBindingD);
    }
}
