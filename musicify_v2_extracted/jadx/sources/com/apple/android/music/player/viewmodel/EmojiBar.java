package com.apple.android.music.player.viewmodel;

import C3.C0993k;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC3317s;
import com.apple.android.music.common.views.S;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.utils.f1;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.n;
import p042bi.o;
import p338q8.C6089r3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/player/viewmodel/EmojiBar;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "emojiArrString", "", "setEmojis", "([Ljava/lang/String;)V", EmojiClass.TABLE_NAME, "setSelectedEmoji", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "h", "Landroidx/lifecycle/MutableLiveData;", "getOnEmojiBarEmojiSelectedLiveData", "()Landroidx/lifecycle/MutableLiveData;", "onEmojiBarEmojiSelectedLiveData", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiBar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f47106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f47107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LayoutInflater f47108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f47109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f47111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f47112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final MutableLiveData<String> onEmojiBarEmojiSelectedLiveData;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f47114j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiBar(Context context) {
        super(context);
        l.g(context, "context");
        this.f47111f = new String[0];
        this.f47112g = true;
        this.onEmojiBarEmojiSelectedLiveData = new MutableLiveData<>();
        setOrientation(0);
        setBackground(getContext().getDrawable(R.drawable.rounded_background_24));
        setEmojis(new String[]{"👍", "❤️", "🎉", "🔥", "👎", "💔"});
        setGravity(17);
        f1.c(getContext().getResources().getDimension(R.dimen.emoji_size_22), getContext());
        this.f47110e = (int) getContext().getResources().getDimension(R.dimen.margin_18);
        this.f47108c = LayoutInflater.from(getContext());
    }

    public final void a() {
        if (this.f47114j) {
            View view = this.f47106a;
            if (view != null) {
                removeView(view);
                this.f47106a = null;
            }
            if (this.f47107b == null) {
                String str = this.f47109d;
                if (str == null) {
                    C0993k.e();
                    return;
                }
                View viewB = b(str);
                viewB.toString();
                addView(viewB);
                viewB.setPadding((int) f1.b(9.0f, getContext()), 0, (int) f1.b(6.0f, getContext()), 0);
                this.f47107b = viewB;
                return;
            }
            return;
        }
        if (this.f47112g) {
            View view2 = this.f47107b;
            if (view2 != null) {
                removeView(view2);
                this.f47107b = null;
            }
            if (this.f47106a == null) {
                LayoutInflater layoutInflater = this.f47108c;
                View viewInflate = layoutInflater != null ? layoutInflater.inflate(R.layout.more_emojis_button, (ViewGroup) null) : null;
                this.f47106a = viewInflate;
                if (viewInflate != null) {
                    viewInflate.setOnClickListener(new ViewOnClickListenerC3317s(this, 1));
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.emoji_bar_moreicon_size);
                layoutParams.height = dimensionPixelSize;
                layoutParams.width = dimensionPixelSize;
                layoutParams.setMargins(this.f47110e / 2, 0, (int) getContext().getResources().getDimension(R.dimen.smaller_margin_12), 0);
                View view3 = this.f47106a;
                if (view3 != null) {
                    view3.setLayoutParams(layoutParams);
                }
                addView(this.f47106a);
            }
        }
    }

    public final View b(String str) {
        LayoutInflater layoutInflater = this.f47108c;
        l.d(layoutInflater);
        ViewDataBinding viewDataBindingD = g.d(layoutInflater, R.layout.emojibar_emoji_item, null, false, g.f30585b);
        l.f(viewDataBindingD, "inflate(...)");
        C6089r3 c6089r3 = (C6089r3) viewDataBindingD;
        c6089r3.o0(str);
        c6089r3.p0(Boolean.valueOf(l.c(str, this.f47109d)));
        S s10 = new S(str, 1, this);
        View view = c6089r3.f30564d;
        view.setOnClickListener(s10);
        return view;
    }

    public final MutableLiveData<String> getOnEmojiBarEmojiSelectedLiveData() {
        return this.onEmojiBarEmojiSelectedLiveData;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (String str : this.f47111f) {
            addView(b(str));
        }
        a();
        if (this.f47114j) {
            setPadding((int) f1.b(7.0f, getContext()), 0, (int) f1.b(7.0f, getContext()), 0);
        } else if (this.f47112g) {
            setPadding((int) f1.b(7.0f, getContext()), 0, (int) f1.b(3.0f, getContext()), 0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec((int) getResources().getDimension(R.dimen.emoji_bar_height), C.BUFFER_FLAG_ENCRYPTED));
    }

    public final void setEmojis(String[] emojiArrString) {
        l.g(emojiArrString, "emojiArrString");
        this.f47111f = emojiArrString;
    }

    public final void setSelectedEmoji(String emoji) {
        this.f47109d = emoji;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!(i11 < getChildCount())) {
                if (emoji != null && !n.N(this.f47111f, emoji)) {
                    this.f47114j = true;
                    a();
                    return;
                } else {
                    if (emoji != null || this.f47107b == null) {
                        return;
                    }
                    this.f47114j = false;
                    a();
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
                o.z();
                throw null;
            }
            C6089r3 c6089r3 = (C6089r3) g.c(childAt);
            if (c6089r3 != null) {
                c6089r3.p0(Boolean.valueOf(l.c((String) c6089r3.f73094Z, this.f47109d)));
            }
            i11 = i12;
            i10 = i13;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        l.g(context, "context");
        l.g(attrs, "attrs");
        this.f47111f = new String[0];
        this.f47112g = true;
        this.onEmojiBarEmojiSelectedLiveData = new MutableLiveData<>();
        setOrientation(0);
        setBackground(getContext().getDrawable(R.drawable.rounded_background_24));
        setEmojis(new String[]{"👍", "❤️", "🎉", "🔥", "👎", "💔"});
        setGravity(17);
        f1.c(getContext().getResources().getDimension(R.dimen.emoji_size_22), getContext());
        this.f47110e = (int) getContext().getResources().getDimension(R.dimen.margin_18);
        this.f47108c = LayoutInflater.from(getContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiBar(Context context, AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        l.g(context, "context");
        l.g(attrs, "attrs");
        this.f47111f = new String[0];
        this.f47112g = true;
        this.onEmojiBarEmojiSelectedLiveData = new MutableLiveData<>();
        setOrientation(0);
        setBackground(getContext().getDrawable(R.drawable.rounded_background_24));
        setEmojis(new String[]{"👍", "❤️", "🎉", "🔥", "👎", "💔"});
        setGravity(17);
        f1.c(getContext().getResources().getDimension(R.dimen.emoji_size_22), getContext());
        this.f47110e = (int) getContext().getResources().getDimension(R.dimen.margin_18);
        this.f47108c = LayoutInflater.from(getContext());
    }
}
