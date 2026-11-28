package Fa;

import Gj.A;
import android.content.Context;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.common.MLArtworkObserver;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.search.fragments.viewpager.F;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.i1;
import java.util.List;
import p338q8.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k extends p054c8.h<c> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f4182H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f4183L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f4184M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f4185Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f4186T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f4187U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Integer f4188V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f4189W;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public MediaEntity f4190x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f4191y;

    /* JADX WARN: Code duplicated, block: B:115:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:117:0x0300  */
    /* JADX WARN: Code duplicated, block: B:124:0x031c  */
    /* JADX WARN: Code duplicated, block: B:126:0x033b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0373  */
    /* JADX WARN: Code duplicated, block: B:130:0x037e  */
    /* JADX WARN: Code duplicated, block: B:131:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:158:0x0424  */
    /* JADX WARN: Code duplicated, block: B:160:0x042a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0430  */
    /* JADX WARN: Code duplicated, block: B:163:0x043b  */
    /* JADX WARN: Code duplicated, block: B:166:0x044d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0455  */
    /* JADX WARN: Code duplicated, block: B:22:0x011e  */
    /* JADX WARN: Code duplicated, block: B:23:0x012a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0131  */
    /* JADX WARN: Code duplicated, block: B:26:0x0137  */
    /* JADX WARN: Code duplicated, block: B:28:0x013d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0143  */
    /* JADX WARN: Code duplicated, block: B:31:0x0149  */
    /* JADX WARN: Code duplicated, block: B:32:0x014f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0173  */
    /* JADX WARN: Code duplicated, block: B:41:0x0179  */
    /* JADX WARN: Code duplicated, block: B:43:0x017f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0185  */
    /* JADX WARN: Code duplicated, block: B:46:0x018b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0191  */
    /* JADX WARN: Code duplicated, block: B:49:0x0199  */
    /* JADX WARN: Code duplicated, block: B:50:0x019f  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x0201  */
    /* JADX WARN: Code duplicated, block: B:75:0x0211  */
    /* JADX WARN: Code duplicated, block: B:80:0x023e  */
    /* JADX WARN: Code duplicated, block: B:81:0x025c  */
    /* JADX WARN: Code duplicated, block: B:84:0x026b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0271  */
    /* JADX WARN: Code duplicated, block: B:87:0x0276  */
    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void i(c holder) {
        float imageAspectRatio;
        String imageUrl;
        Context context;
        Integer numValueOf;
        String string;
        int i10;
        Boolean isFromLibrary;
        Boolean bool;
        int i11;
        int iH;
        View view;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num;
        Meta meta;
        List<Snippet> snippets;
        List<Snippet> list;
        String text;
        kotlin.jvm.internal.l.g(holder, "holder");
        super.i(holder);
        if (L()) {
            holder.f().setVisibility(0);
        } else {
            holder.f().setVisibility(4);
        }
        MediaEntity mediaEntity = this.f4190x;
        if (mediaEntity.getContentType() == 7) {
            holder.h().setVisibility(8);
        } else {
            if (mediaEntity.getContentType() != 37 || ((imageUrl = mediaEntity.getImageUrl()) != null && !A.Q(imageUrl))) {
                holder.h().setVisibility(0);
                holder.g().setVisibility(0);
                holder.j().setVisibility(8);
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                if (collectionItemView != null) {
                    holder.g().setAspectRatio(collectionItemView.getImageAspectRatio());
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                    DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                    delegatingCollectionItemView.getLiveImageUrls().observe(this, new MLArtworkObserver(holder.g(), delegatingCollectionItemView, p199j7.a.BOUNDED_BOX));
                    delegatingCollectionItemView.notifyInitialImageUrl();
                }
                holder.e().setVisibility(8);
                i1.s(holder.m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
                CustomTextView customTextViewM = holder.m();
                p144gc.d dVarD = p144gc.d.d();
                Context context2 = holder.m().getContext();
                dVarD.getClass();
                G0.s(customTextViewM, mediaEntity, !p144gc.d.c(context2));
                G0.u(holder.m(), this.f4183L);
                holder.d().setEnabled(!this.f4183L);
                context = holder.l().getContext();
                kotlin.jvm.internal.l.f(context, "getContext(...)");
                mediaEntity.getTitle();
                mediaEntity.getContentType();
                numValueOf = Integer.valueOf(mediaEntity.getContentType());
                if (numValueOf.intValue() == 6) {
                    string = context.getString(R.string.topresult_artist);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                } else if (numValueOf.intValue() == 3) {
                    string = F.a.c(context, mediaEntity);
                } else if (numValueOf.intValue() == 1) {
                    string = F.a.j(context, mediaEntity);
                } else if (numValueOf.intValue() == 4) {
                    string = F.a.g(context, mediaEntity);
                } else if (numValueOf.intValue() != 11 || numValueOf.intValue() == 12) {
                    string = F.a.d(context, mediaEntity);
                } else if (numValueOf.intValue() == 9) {
                    string = F.a.k(context, mediaEntity);
                } else if (numValueOf.intValue() == 2) {
                    string = F.a.m(context, mediaEntity);
                } else if (numValueOf.intValue() == 14) {
                    string = F.a.l(context, mediaEntity);
                } else if (numValueOf.intValue() == 33) {
                    string = F.a.h(context, mediaEntity);
                } else if (numValueOf.intValue() == 27) {
                    string = F.a.e(context, mediaEntity);
                } else if (numValueOf.intValue() == 30) {
                    string = F.a.f(context, mediaEntity);
                } else if (numValueOf.intValue() == 10) {
                    string = context.getString(R.string.topresult_category);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                } else if (numValueOf.intValue() == 15) {
                    string = context.getString(R.string.topresult_category);
                } else if (numValueOf.intValue() == 37) {
                    string = F.a.i(context, mediaEntity);
                } else if (numValueOf.intValue() == 7) {
                    string = context.getString(R.string.topresult_composer);
                } else if (numValueOf.intValue() == 45) {
                    string = context.getString(R.string.topresult_record_label);
                } else {
                    mediaEntity.getTitle();
                    mediaEntity.getContentType();
                    string = null;
                }
                if (string != null || string.length() == 0) {
                    i10 = 0;
                    holder.l().setVisibility(8);
                } else {
                    TextView textViewL = holder.l();
                    C4153i c4153i = C4153i.f51285a;
                    i10 = 0;
                    textViewL.setText(Html.fromHtml(string, 0));
                    holder.l().setVisibility(0);
                }
                isFromLibrary = mediaEntity.getIsFromLibrary();
                bool = Boolean.TRUE;
                if (kotlin.jvm.internal.l.c(isFromLibrary, bool)) {
                    holder.k().setVisibility(i10);
                    holder.k().setText(holder.k().getContext().getText(R.string.recentlysearched_from_your_library));
                } else {
                    holder.k().setVisibility(8);
                }
                if (1 != mediaEntity.getContentType()) {
                    i11 = 8;
                    if (!kotlin.jvm.internal.l.c(mediaEntity.getIsFromLibrary(), bool)) {
                        holder.k().setVisibility(8);
                    }
                } else {
                    meta = mediaEntity.getMeta();
                    if (meta != null) {
                        snippets = meta.getSnippets();
                    } else {
                        snippets = null;
                    }
                    list = snippets;
                    if (list != null || list.isEmpty() || kotlin.jvm.internal.l.c(mediaEntity.getIsFromLibrary(), bool)) {
                        i11 = 8;
                        if (!kotlin.jvm.internal.l.c(mediaEntity.getIsFromLibrary(), bool)) {
                            holder.k().setVisibility(8);
                        }
                    } else {
                        Meta meta2 = mediaEntity.getMeta();
                        List<Snippet> snippets2 = meta2 != null ? meta2.getSnippets() : null;
                        List<Snippet> list2 = snippets2;
                        if (list2 == null || list2.isEmpty() || (text = snippets2.get(0).getText()) == null || A.Q(text)) {
                            i11 = 8;
                            holder.k().setVisibility(8);
                        } else {
                            holder.k().setVisibility(0);
                            CustomTextView customTextViewK = holder.k();
                            Context context3 = holder.k().getContext();
                            kotlin.jvm.internal.l.f(context3, "getContext(...)");
                            CharSequence charSequenceA = F.a.a(context3, snippets2.get(0).getText());
                            if (charSequenceA == null) {
                                charSequenceA = "";
                            }
                            customTextViewK.setText(charSequenceA);
                            i11 = 8;
                        }
                    }
                }
                if (mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) {
                    holder.c().setVisibility(4);
                    holder.n().setVisibility(0);
                    com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
                    int i12 = this.f4185Q;
                    aVar.getClass();
                    iH = com.apple.android.music.download.controller.a.h(i12);
                    mediaEntity.getTitle();
                    if (iH != 0) {
                        holder.n().setImageDrawable(Bj.a.f(holder.n().getContext(), iH));
                        TintableImageView tintableImageViewN = holder.n();
                        L7.b bVar = L7.b.f11625a;
                        Context context4 = holder.n().getContext();
                        kotlin.jvm.internal.l.f(context4, "getContext(...)");
                        int i13 = this.f4185Q;
                        bVar.getClass();
                        tintableImageViewN.setContentDescription(L7.b.a(context4, i13));
                        L7.b.b(holder.n());
                    } else {
                        holder.n().setVisibility(4);
                    }
                } else {
                    holder.n().setVisibility(i11);
                }
                if (this.f4185Q == 2) {
                    holder.n().setVisibility(4);
                    holder.c().setVisibility(0);
                    holder.c().setDownloadProgress(this.f4186T);
                    holder.c().setContentDescription(TrackActionButton.i(this.f4186T, holder.c().getContext()));
                } else {
                    holder.c().setVisibility(8);
                }
                if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2 || mediaEntity.getContentType() == 30 || mediaEntity.getContentType() == 27 || mediaEntity.getContentType() == 14) && !K()) {
                    holder.i().setVisibility(0);
                } else {
                    holder.i().setVisibility(8);
                }
                if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) && K() && !this.f4183L) {
                    holder.d().setVisibility(0);
                    holder.d().setChecked(N());
                } else {
                    holder.d().setVisibility(8);
                }
                view = holder.f4159n;
                if (view != null) {
                    kotlin.jvm.internal.l.m("root");
                    throw null;
                }
                layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                num = this.f4188V;
                if (num != null) {
                    int iIntValue = num.intValue();
                    marginLayoutParams.setMarginStart(iIntValue);
                    marginLayoutParams.setMarginEnd(iIntValue);
                } else {
                    marginLayoutParams.setMarginStart(0);
                    marginLayoutParams.setMarginEnd(0);
                }
                view.setLayoutParams(marginLayoutParams);
                holder.b(imageAspectRatio, M());
            }
            holder.g().setVisibility(8);
            holder.j().setVisibility(0);
            holder.j().setUserName(mediaEntity.getTitle());
        }
        imageAspectRatio = 1.0f;
        holder.e().setVisibility(8);
        i1.s(holder.m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
        CustomTextView customTextViewM2 = holder.m();
        p144gc.d dVarD2 = p144gc.d.d();
        Context context5 = holder.m().getContext();
        dVarD2.getClass();
        G0.s(customTextViewM2, mediaEntity, !p144gc.d.c(context5));
        G0.u(holder.m(), this.f4183L);
        holder.d().setEnabled(!this.f4183L);
        context = holder.l().getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        mediaEntity.getTitle();
        mediaEntity.getContentType();
        numValueOf = Integer.valueOf(mediaEntity.getContentType());
        if (numValueOf.intValue() == 6) {
            string = context.getString(R.string.topresult_artist);
            kotlin.jvm.internal.l.f(string, "getString(...)");
        } else if (numValueOf.intValue() == 3) {
            string = F.a.c(context, mediaEntity);
        } else if (numValueOf.intValue() == 1) {
            string = F.a.j(context, mediaEntity);
        } else if (numValueOf.intValue() == 4) {
            string = F.a.g(context, mediaEntity);
        } else if (numValueOf.intValue() != 11) {
            string = F.a.d(context, mediaEntity);
        } else if (numValueOf.intValue() == 9) {
            string = F.a.k(context, mediaEntity);
        } else if (numValueOf.intValue() == 2) {
            string = F.a.m(context, mediaEntity);
        } else if (numValueOf.intValue() == 14) {
            string = F.a.l(context, mediaEntity);
        } else if (numValueOf.intValue() == 33) {
            string = F.a.h(context, mediaEntity);
        } else if (numValueOf.intValue() == 27) {
            string = F.a.e(context, mediaEntity);
        } else if (numValueOf.intValue() == 30) {
            string = F.a.f(context, mediaEntity);
        } else if (numValueOf.intValue() == 10) {
            string = context.getString(R.string.topresult_category);
            kotlin.jvm.internal.l.f(string, "getString(...)");
        } else if (numValueOf.intValue() == 15) {
            string = context.getString(R.string.topresult_category);
        } else if (numValueOf.intValue() == 37) {
            string = F.a.i(context, mediaEntity);
        } else if (numValueOf.intValue() == 7) {
            string = context.getString(R.string.topresult_composer);
        } else if (numValueOf.intValue() == 45) {
            string = context.getString(R.string.topresult_record_label);
        } else {
            mediaEntity.getTitle();
            mediaEntity.getContentType();
            string = null;
        }
        if (string != null) {
            i10 = 0;
            holder.l().setVisibility(8);
        } else {
            i10 = 0;
            holder.l().setVisibility(8);
        }
        isFromLibrary = mediaEntity.getIsFromLibrary();
        bool = Boolean.TRUE;
        if (kotlin.jvm.internal.l.c(isFromLibrary, bool)) {
            holder.k().setVisibility(i10);
            holder.k().setText(holder.k().getContext().getText(R.string.recentlysearched_from_your_library));
        } else {
            holder.k().setVisibility(8);
        }
        if (1 != mediaEntity.getContentType()) {
            i11 = 8;
            if (!kotlin.jvm.internal.l.c(mediaEntity.getIsFromLibrary(), bool)) {
                holder.k().setVisibility(8);
            }
        } else {
            meta = mediaEntity.getMeta();
            if (meta != null) {
                snippets = meta.getSnippets();
            } else {
                snippets = null;
            }
            list = snippets;
            if (list != null) {
                i11 = 8;
                if (!kotlin.jvm.internal.l.c(mediaEntity.getIsFromLibrary(), bool)) {
                    holder.k().setVisibility(8);
                }
            } else {
                i11 = 8;
                if (!kotlin.jvm.internal.l.c(mediaEntity.getIsFromLibrary(), bool)) {
                    holder.k().setVisibility(8);
                }
            }
        }
        if (mediaEntity.getContentType() != 1) {
            holder.c().setVisibility(4);
            holder.n().setVisibility(0);
            com.apple.android.music.download.controller.a aVar2 = com.apple.android.music.download.controller.a.f43025a;
            int i14 = this.f4185Q;
            aVar2.getClass();
            iH = com.apple.android.music.download.controller.a.h(i14);
            mediaEntity.getTitle();
            if (iH != 0) {
                holder.n().setImageDrawable(Bj.a.f(holder.n().getContext(), iH));
                TintableImageView tintableImageViewN2 = holder.n();
                L7.b bVar2 = L7.b.f11625a;
                Context context6 = holder.n().getContext();
                kotlin.jvm.internal.l.f(context6, "getContext(...)");
                int i15 = this.f4185Q;
                bVar2.getClass();
                tintableImageViewN2.setContentDescription(L7.b.a(context6, i15));
                L7.b.b(holder.n());
            } else {
                holder.n().setVisibility(4);
            }
        } else {
            holder.c().setVisibility(4);
            holder.n().setVisibility(0);
            com.apple.android.music.download.controller.a aVar3 = com.apple.android.music.download.controller.a.f43025a;
            int i16 = this.f4185Q;
            aVar3.getClass();
            iH = com.apple.android.music.download.controller.a.h(i16);
            mediaEntity.getTitle();
            if (iH != 0) {
                holder.n().setImageDrawable(Bj.a.f(holder.n().getContext(), iH));
                TintableImageView tintableImageViewN3 = holder.n();
                L7.b bVar3 = L7.b.f11625a;
                Context context7 = holder.n().getContext();
                kotlin.jvm.internal.l.f(context7, "getContext(...)");
                int i17 = this.f4185Q;
                bVar3.getClass();
                tintableImageViewN3.setContentDescription(L7.b.a(context7, i17));
                L7.b.b(holder.n());
            } else {
                holder.n().setVisibility(4);
            }
        }
        if (this.f4185Q == 2) {
            holder.n().setVisibility(4);
            holder.c().setVisibility(0);
            holder.c().setDownloadProgress(this.f4186T);
            holder.c().setContentDescription(TrackActionButton.i(this.f4186T, holder.c().getContext()));
        } else {
            holder.c().setVisibility(8);
        }
        if (mediaEntity.getContentType() != 1) {
            holder.i().setVisibility(0);
        } else {
            holder.i().setVisibility(0);
        }
        if (mediaEntity.getContentType() != 1) {
            holder.d().setVisibility(0);
            holder.d().setChecked(N());
        } else {
            holder.d().setVisibility(0);
            holder.d().setChecked(N());
        }
        view = holder.f4159n;
        if (view != null) {
            kotlin.jvm.internal.l.m("root");
            throw null;
        }
        layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        num = this.f4188V;
        if (num != null) {
            int iIntValue2 = num.intValue();
            marginLayoutParams.setMarginStart(iIntValue2);
            marginLayoutParams.setMarginEnd(iIntValue2);
        } else {
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
        }
        view.setLayoutParams(marginLayoutParams);
        holder.b(imageAspectRatio, M());
    }

    public abstract boolean K();

    public abstract boolean L();

    public abstract boolean M();

    public abstract boolean N();
}
