package com.apple.android.music.player.viewmodel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC11020s;
import com.apple.android.music.common.views.ViewOnClickListenerC12102S;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.utils.C15557f1;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;
import p829q8.C22614r3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/player/viewmodel/EmojiBar;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "emojiArrString", "", "setEmojis", "([Ljava/lang/String;)V", EmojiClass.TABLE_NAME, "setSelectedEmoji", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "h", "Landroidx/lifecycle/MutableLiveData;", "getOnEmojiBarEmojiSelectedLiveData", "()Landroidx/lifecycle/MutableLiveData;", "onEmojiBarEmojiSelectedLiveData", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiBar extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public View f48384a;

    /* JADX INFO: renamed from: b */
    public View f48385b;

    /* JADX INFO: renamed from: c */
    public final LayoutInflater f48386c;

    /* JADX INFO: renamed from: d */
    public String f48387d;

    /* JADX INFO: renamed from: e */
    public final int f48388e;

    /* JADX INFO: renamed from: f */
    public String[] f48389f;

    /* JADX INFO: renamed from: g */
    public boolean f48390g;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final MutableLiveData<String> onEmojiBarEmojiSelectedLiveData;

    /* JADX INFO: renamed from: j */
    public boolean f48392j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiBar(Context context) {
        super(context);
        C19981l.m26525g(context, "context");
        this.f48389f = new String[0];
        this.f48390g = true;
        this.onEmojiBarEmojiSelectedLiveData = new MutableLiveData<>();
        setOrientation(0);
        setBackground(getContext().getDrawable(R.drawable.rounded_background_24));
        setEmojis(new String[]{"👍", "❤️", "🎉", "🔥", "👎", "💔"});
        setGravity(17);
        C15557f1.m19399c(getContext().getResources().getDimension(R.dimen.emoji_size_22), getContext());
        this.f48388e = (int) getContext().getResources().getDimension(R.dimen.margin_18);
        this.f48386c = LayoutInflater.from(getContext());
    }

    /* JADX INFO: renamed from: a */
    public final void m17523a() {
        if (this.f48392j) {
            View view = this.f48384a;
            if (view != null) {
                removeView(view);
                this.f48384a = null;
            }
            if (this.f48385b == null) {
                String str = this.f48387d;
                if (str == null) {
                    C0532k.m1028e();
                    return;
                }
                View viewM17524b = m17524b(str);
                viewM17524b.toString();
                addView(viewM17524b);
                viewM17524b.setPadding((int) C15557f1.m19398b(9.0f, getContext()), 0, (int) C15557f1.m19398b(6.0f, getContext()), 0);
                this.f48385b = viewM17524b;
                return;
            }
            return;
        }
        if (this.f48390g) {
            View view2 = this.f48385b;
            if (view2 != null) {
                removeView(view2);
                this.f48385b = null;
            }
            if (this.f48384a == null) {
                LayoutInflater layoutInflater = this.f48386c;
                View viewInflate = layoutInflater != null ? layoutInflater.inflate(R.layout.more_emojis_button, (ViewGroup) null) : null;
                this.f48384a = viewInflate;
                if (viewInflate != null) {
                    viewInflate.setOnClickListener(new ViewOnClickListenerC11020s(this, 1));
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.emoji_bar_moreicon_size);
                layoutParams.height = dimensionPixelSize;
                layoutParams.width = dimensionPixelSize;
                layoutParams.setMargins(this.f48388e / 2, 0, (int) getContext().getResources().getDimension(R.dimen.smaller_margin_12), 0);
                View view3 = this.f48384a;
                if (view3 != null) {
                    view3.setLayoutParams(layoutParams);
                }
                addView(this.f48384a);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final View m17524b(String str) {
        LayoutInflater layoutInflater = this.f48386c;
        C19981l.m26522d(layoutInflater);
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(layoutInflater, R.layout.emojibar_emoji_item, null, false, C8878g.f31039b);
        C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
        C22614r3 c22614r3 = (C22614r3) viewDataBindingM11715d;
        c22614r3.m29032o0(str);
        c22614r3.m29033p0(Boolean.valueOf(C19981l.m26521c(str, this.f48387d)));
        ViewOnClickListenerC12102S viewOnClickListenerC12102S = new ViewOnClickListenerC12102S(str, 1, this);
        View view = c22614r3.f31017d;
        view.setOnClickListener(viewOnClickListenerC12102S);
        return view;
    }

    public final MutableLiveData<String> getOnEmojiBarEmojiSelectedLiveData() {
        return this.onEmojiBarEmojiSelectedLiveData;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (String str : this.f48389f) {
            addView(m17524b(str));
        }
        m17523a();
        if (this.f48392j) {
            setPadding((int) C15557f1.m19398b(7.0f, getContext()), 0, (int) C15557f1.m19398b(7.0f, getContext()), 0);
        } else if (this.f48390g) {
            setPadding((int) C15557f1.m19398b(7.0f, getContext()), 0, (int) C15557f1.m19398b(3.0f, getContext()), 0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec((int) getResources().getDimension(R.dimen.emoji_bar_height), C16311C.BUFFER_FLAG_ENCRYPTED));
    }

    public final void setEmojis(String[] emojiArrString) {
        C19981l.m26525g(emojiArrString, "emojiArrString");
        this.f48389f = emojiArrString;
    }

    public final void setSelectedEmoji(String emoji) {
        this.f48387d = emoji;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!(i11 < getChildCount())) {
                if (emoji != null && !C10075n.m14354N(this.f48389f, emoji)) {
                    this.f48392j = true;
                    m17523a();
                    return;
                } else {
                    if (emoji != null || this.f48385b == null) {
                        return;
                    }
                    this.f48392j = false;
                    m17523a();
                    return;
                }
            }
            int i12 = i11 + 1;
            View childAt = getChildAt(i11);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            int i13 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            C22614r3 c22614r3 = (C22614r3) C8878g.m11714c(childAt);
            if (c22614r3 != null) {
                c22614r3.m29033p0(Boolean.valueOf(C19981l.m26521c((String) c22614r3.f74802Z, this.f48387d)));
            }
            i11 = i12;
            i10 = i13;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(attrs, "attrs");
        this.f48389f = new String[0];
        this.f48390g = true;
        this.onEmojiBarEmojiSelectedLiveData = new MutableLiveData<>();
        setOrientation(0);
        setBackground(getContext().getDrawable(R.drawable.rounded_background_24));
        setEmojis(new String[]{"👍", "❤️", "🎉", "🔥", "👎", "💔"});
        setGravity(17);
        C15557f1.m19399c(getContext().getResources().getDimension(R.dimen.emoji_size_22), getContext());
        this.f48388e = (int) getContext().getResources().getDimension(R.dimen.margin_18);
        this.f48386c = LayoutInflater.from(getContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiBar(Context context, AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(attrs, "attrs");
        this.f48389f = new String[0];
        this.f48390g = true;
        this.onEmojiBarEmojiSelectedLiveData = new MutableLiveData<>();
        setOrientation(0);
        setBackground(getContext().getDrawable(R.drawable.rounded_background_24));
        setEmojis(new String[]{"👍", "❤️", "🎉", "🔥", "👎", "💔"});
        setGravity(17);
        C15557f1.m19399c(getContext().getResources().getDimension(R.dimen.emoji_size_22), getContext());
        this.f48388e = (int) getContext().getResources().getDimension(R.dimen.margin_18);
        this.f48386c = LayoutInflater.from(getContext());
    }
}
