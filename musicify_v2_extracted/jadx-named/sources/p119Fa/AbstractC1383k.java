package p119Fa;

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
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.search.fragments.viewpager.C14681F;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15566i1;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p041Bj.C0433a;
import p149Gj.C1708A;
import p240L7.C3479b;
import p579c8.AbstractC10157h;
import p658gc.C18715d;
import p709j7.EnumC19326a;
import p829q8.C21972G0;

/* JADX INFO: renamed from: Fa.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1383k extends AbstractC10157h<C1375c> {

    /* JADX INFO: renamed from: H */
    public boolean f4200H;

    /* JADX INFO: renamed from: L */
    public boolean f4201L;

    /* JADX INFO: renamed from: M */
    public boolean f4202M;

    /* JADX INFO: renamed from: Q */
    public int f4203Q;

    /* JADX INFO: renamed from: T */
    public float f4204T;

    /* JADX INFO: renamed from: U */
    public boolean f4205U;

    /* JADX INFO: renamed from: V */
    public Integer f4206V;

    /* JADX INFO: renamed from: W */
    public boolean f4207W;

    /* JADX INFO: renamed from: x */
    public MediaEntity f4208x;

    /* JADX INFO: renamed from: y */
    public String f4209y;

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
    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(C1375c holder) {
        float imageAspectRatio;
        String imageUrl;
        Context context;
        Integer numValueOf;
        String string;
        int i10;
        Boolean isFromLibrary;
        Boolean bool;
        int i11;
        int iM16312h;
        View view;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num;
        Meta meta;
        List<Snippet> snippets;
        List<Snippet> list;
        String text;
        C19981l.m26525g(holder, "holder");
        super.mo2334i(holder);
        if (mo2379L()) {
            holder.m2353f().setVisibility(0);
        } else {
            holder.m2353f().setVisibility(4);
        }
        MediaEntity mediaEntity = this.f4208x;
        if (mediaEntity.getContentType() == 7) {
            holder.m2355h().setVisibility(8);
        } else {
            if (mediaEntity.getContentType() != 37 || ((imageUrl = mediaEntity.getImageUrl()) != null && !C1708A.m2860Q(imageUrl))) {
                holder.m2355h().setVisibility(0);
                holder.m2354g().setVisibility(0);
                holder.m2357j().setVisibility(8);
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                if (collectionItemView != null) {
                    holder.m2354g().setAspectRatio(collectionItemView.getImageAspectRatio());
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                    DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                    delegatingCollectionItemView.getLiveImageUrls().observe(this, new MLArtworkObserver(holder.m2354g(), delegatingCollectionItemView, EnumC19326a.BOUNDED_BOX));
                    delegatingCollectionItemView.notifyInitialImageUrl();
                }
                holder.m2352e().setVisibility(8);
                C15566i1.m19451s(holder.m2360m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
                CustomTextView customTextViewM2360m = holder.m2360m();
                C18715d c18715dM24829d = C18715d.m24829d();
                Context context2 = holder.m2360m().getContext();
                c18715dM24829d.getClass();
                C21972G0.m28628s(customTextViewM2360m, mediaEntity, !C18715d.m24828c(context2));
                C21972G0.m28630u(holder.m2360m(), this.f4201L);
                holder.m2351d().setEnabled(!this.f4201L);
                context = holder.m2359l().getContext();
                C19981l.m26524f(context, "getContext(...)");
                mediaEntity.getTitle();
                mediaEntity.getContentType();
                numValueOf = Integer.valueOf(mediaEntity.getContentType());
                if (numValueOf.intValue() == 6) {
                    string = context.getString(R.string.topresult_artist);
                    C19981l.m26524f(string, "getString(...)");
                } else if (numValueOf.intValue() == 3) {
                    string = C14681F.a.m18884c(context, mediaEntity);
                } else if (numValueOf.intValue() == 1) {
                    string = C14681F.a.m18891j(context, mediaEntity);
                } else if (numValueOf.intValue() == 4) {
                    string = C14681F.a.m18888g(context, mediaEntity);
                } else if (numValueOf.intValue() != 11 || numValueOf.intValue() == 12) {
                    string = C14681F.a.m18885d(context, mediaEntity);
                } else if (numValueOf.intValue() == 9) {
                    string = C14681F.a.m18892k(context, mediaEntity);
                } else if (numValueOf.intValue() == 2) {
                    string = C14681F.a.m18894m(context, mediaEntity);
                } else if (numValueOf.intValue() == 14) {
                    string = C14681F.a.m18893l(context, mediaEntity);
                } else if (numValueOf.intValue() == 33) {
                    string = C14681F.a.m18889h(context, mediaEntity);
                } else if (numValueOf.intValue() == 27) {
                    string = C14681F.a.m18886e(context, mediaEntity);
                } else if (numValueOf.intValue() == 30) {
                    string = C14681F.a.m18887f(context, mediaEntity);
                } else if (numValueOf.intValue() == 10) {
                    string = context.getString(R.string.topresult_category);
                    C19981l.m26524f(string, "getString(...)");
                } else if (numValueOf.intValue() == 15) {
                    string = context.getString(R.string.topresult_category);
                } else if (numValueOf.intValue() == 37) {
                    string = C14681F.a.m18890i(context, mediaEntity);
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
                    holder.m2359l().setVisibility(8);
                } else {
                    TextView textViewM2359l = holder.m2359l();
                    C15564i c15564i = C15564i.f52666a;
                    i10 = 0;
                    textViewM2359l.setText(Html.fromHtml(string, 0));
                    holder.m2359l().setVisibility(0);
                }
                isFromLibrary = mediaEntity.getIsFromLibrary();
                bool = Boolean.TRUE;
                if (C19981l.m26521c(isFromLibrary, bool)) {
                    holder.m2358k().setVisibility(i10);
                    holder.m2358k().setText(holder.m2358k().getContext().getText(R.string.recentlysearched_from_your_library));
                } else {
                    holder.m2358k().setVisibility(8);
                }
                if (1 != mediaEntity.getContentType()) {
                    i11 = 8;
                    if (!C19981l.m26521c(mediaEntity.getIsFromLibrary(), bool)) {
                        holder.m2358k().setVisibility(8);
                    }
                } else {
                    meta = mediaEntity.getMeta();
                    if (meta != null) {
                        snippets = meta.getSnippets();
                    } else {
                        snippets = null;
                    }
                    list = snippets;
                    if (list != null || list.isEmpty() || C19981l.m26521c(mediaEntity.getIsFromLibrary(), bool)) {
                        i11 = 8;
                        if (!C19981l.m26521c(mediaEntity.getIsFromLibrary(), bool)) {
                            holder.m2358k().setVisibility(8);
                        }
                    } else {
                        Meta meta2 = mediaEntity.getMeta();
                        List<Snippet> snippets2 = meta2 != null ? meta2.getSnippets() : null;
                        List<Snippet> list2 = snippets2;
                        if (list2 == null || list2.isEmpty() || (text = snippets2.get(0).getText()) == null || C1708A.m2860Q(text)) {
                            i11 = 8;
                            holder.m2358k().setVisibility(8);
                        } else {
                            holder.m2358k().setVisibility(0);
                            CustomTextView customTextViewM2358k = holder.m2358k();
                            Context context3 = holder.m2358k().getContext();
                            C19981l.m26524f(context3, "getContext(...)");
                            CharSequence charSequenceM18882a = C14681F.a.m18882a(context3, snippets2.get(0).getText());
                            if (charSequenceM18882a == null) {
                                charSequenceM18882a = "";
                            }
                            customTextViewM2358k.setText(charSequenceM18882a);
                            i11 = 8;
                        }
                    }
                }
                if (mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) {
                    holder.m2350c().setVisibility(4);
                    holder.m2361n().setVisibility(0);
                    C12357a c12357a = C12357a.f44236a;
                    int i12 = this.f4203Q;
                    c12357a.getClass();
                    iM16312h = C12357a.m16312h(i12);
                    mediaEntity.getTitle();
                    if (iM16312h != 0) {
                        holder.m2361n().setImageDrawable(C0433a.m810f(holder.m2361n().getContext(), iM16312h));
                        TintableImageView tintableImageViewM2361n = holder.m2361n();
                        C3479b c3479b = C3479b.f11759a;
                        Context context4 = holder.m2361n().getContext();
                        C19981l.m26524f(context4, "getContext(...)");
                        int i13 = this.f4203Q;
                        c3479b.getClass();
                        tintableImageViewM2361n.setContentDescription(C3479b.m5405a(context4, i13));
                        C3479b.m5406b(holder.m2361n());
                    } else {
                        holder.m2361n().setVisibility(4);
                    }
                } else {
                    holder.m2361n().setVisibility(i11);
                }
                if (this.f4203Q == 2) {
                    holder.m2361n().setVisibility(4);
                    holder.m2350c().setVisibility(0);
                    holder.m2350c().setDownloadProgress(this.f4204T);
                    holder.m2350c().setContentDescription(TrackActionButton.m15877i(this.f4204T, holder.m2350c().getContext()));
                } else {
                    holder.m2350c().setVisibility(8);
                }
                if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2 || mediaEntity.getContentType() == 30 || mediaEntity.getContentType() == 27 || mediaEntity.getContentType() == 14) && !mo2378K()) {
                    holder.m2356i().setVisibility(0);
                } else {
                    holder.m2356i().setVisibility(8);
                }
                if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) && mo2378K() && !this.f4201L) {
                    holder.m2351d().setVisibility(0);
                    holder.m2351d().setChecked(mo2381N());
                } else {
                    holder.m2351d().setVisibility(8);
                }
                view = holder.f4175n;
                if (view != null) {
                    C19981l.m26531m("root");
                    throw null;
                }
                layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                num = this.f4206V;
                if (num != null) {
                    int iIntValue = num.intValue();
                    marginLayoutParams.setMarginStart(iIntValue);
                    marginLayoutParams.setMarginEnd(iIntValue);
                } else {
                    marginLayoutParams.setMarginStart(0);
                    marginLayoutParams.setMarginEnd(0);
                }
                view.setLayoutParams(marginLayoutParams);
                holder.m2349b(imageAspectRatio, mo2380M());
            }
            holder.m2354g().setVisibility(8);
            holder.m2357j().setVisibility(0);
            holder.m2357j().setUserName(mediaEntity.getTitle());
        }
        imageAspectRatio = 1.0f;
        holder.m2352e().setVisibility(8);
        C15566i1.m19451s(holder.m2360m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
        CustomTextView customTextViewM2360m2 = holder.m2360m();
        C18715d c18715dM24829d2 = C18715d.m24829d();
        Context context5 = holder.m2360m().getContext();
        c18715dM24829d2.getClass();
        C21972G0.m28628s(customTextViewM2360m2, mediaEntity, !C18715d.m24828c(context5));
        C21972G0.m28630u(holder.m2360m(), this.f4201L);
        holder.m2351d().setEnabled(!this.f4201L);
        context = holder.m2359l().getContext();
        C19981l.m26524f(context, "getContext(...)");
        mediaEntity.getTitle();
        mediaEntity.getContentType();
        numValueOf = Integer.valueOf(mediaEntity.getContentType());
        if (numValueOf.intValue() == 6) {
            string = context.getString(R.string.topresult_artist);
            C19981l.m26524f(string, "getString(...)");
        } else if (numValueOf.intValue() == 3) {
            string = C14681F.a.m18884c(context, mediaEntity);
        } else if (numValueOf.intValue() == 1) {
            string = C14681F.a.m18891j(context, mediaEntity);
        } else if (numValueOf.intValue() == 4) {
            string = C14681F.a.m18888g(context, mediaEntity);
        } else if (numValueOf.intValue() != 11) {
            string = C14681F.a.m18885d(context, mediaEntity);
        } else if (numValueOf.intValue() == 9) {
            string = C14681F.a.m18892k(context, mediaEntity);
        } else if (numValueOf.intValue() == 2) {
            string = C14681F.a.m18894m(context, mediaEntity);
        } else if (numValueOf.intValue() == 14) {
            string = C14681F.a.m18893l(context, mediaEntity);
        } else if (numValueOf.intValue() == 33) {
            string = C14681F.a.m18889h(context, mediaEntity);
        } else if (numValueOf.intValue() == 27) {
            string = C14681F.a.m18886e(context, mediaEntity);
        } else if (numValueOf.intValue() == 30) {
            string = C14681F.a.m18887f(context, mediaEntity);
        } else if (numValueOf.intValue() == 10) {
            string = context.getString(R.string.topresult_category);
            C19981l.m26524f(string, "getString(...)");
        } else if (numValueOf.intValue() == 15) {
            string = context.getString(R.string.topresult_category);
        } else if (numValueOf.intValue() == 37) {
            string = C14681F.a.m18890i(context, mediaEntity);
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
            holder.m2359l().setVisibility(8);
        } else {
            i10 = 0;
            holder.m2359l().setVisibility(8);
        }
        isFromLibrary = mediaEntity.getIsFromLibrary();
        bool = Boolean.TRUE;
        if (C19981l.m26521c(isFromLibrary, bool)) {
            holder.m2358k().setVisibility(i10);
            holder.m2358k().setText(holder.m2358k().getContext().getText(R.string.recentlysearched_from_your_library));
        } else {
            holder.m2358k().setVisibility(8);
        }
        if (1 != mediaEntity.getContentType()) {
            i11 = 8;
            if (!C19981l.m26521c(mediaEntity.getIsFromLibrary(), bool)) {
                holder.m2358k().setVisibility(8);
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
                if (!C19981l.m26521c(mediaEntity.getIsFromLibrary(), bool)) {
                    holder.m2358k().setVisibility(8);
                }
            } else {
                i11 = 8;
                if (!C19981l.m26521c(mediaEntity.getIsFromLibrary(), bool)) {
                    holder.m2358k().setVisibility(8);
                }
            }
        }
        if (mediaEntity.getContentType() != 1) {
            holder.m2350c().setVisibility(4);
            holder.m2361n().setVisibility(0);
            C12357a c12357a2 = C12357a.f44236a;
            int i14 = this.f4203Q;
            c12357a2.getClass();
            iM16312h = C12357a.m16312h(i14);
            mediaEntity.getTitle();
            if (iM16312h != 0) {
                holder.m2361n().setImageDrawable(C0433a.m810f(holder.m2361n().getContext(), iM16312h));
                TintableImageView tintableImageViewM2361n2 = holder.m2361n();
                C3479b c3479b2 = C3479b.f11759a;
                Context context6 = holder.m2361n().getContext();
                C19981l.m26524f(context6, "getContext(...)");
                int i15 = this.f4203Q;
                c3479b2.getClass();
                tintableImageViewM2361n2.setContentDescription(C3479b.m5405a(context6, i15));
                C3479b.m5406b(holder.m2361n());
            } else {
                holder.m2361n().setVisibility(4);
            }
        } else {
            holder.m2350c().setVisibility(4);
            holder.m2361n().setVisibility(0);
            C12357a c12357a3 = C12357a.f44236a;
            int i16 = this.f4203Q;
            c12357a3.getClass();
            iM16312h = C12357a.m16312h(i16);
            mediaEntity.getTitle();
            if (iM16312h != 0) {
                holder.m2361n().setImageDrawable(C0433a.m810f(holder.m2361n().getContext(), iM16312h));
                TintableImageView tintableImageViewM2361n3 = holder.m2361n();
                C3479b c3479b3 = C3479b.f11759a;
                Context context7 = holder.m2361n().getContext();
                C19981l.m26524f(context7, "getContext(...)");
                int i17 = this.f4203Q;
                c3479b3.getClass();
                tintableImageViewM2361n3.setContentDescription(C3479b.m5405a(context7, i17));
                C3479b.m5406b(holder.m2361n());
            } else {
                holder.m2361n().setVisibility(4);
            }
        }
        if (this.f4203Q == 2) {
            holder.m2361n().setVisibility(4);
            holder.m2350c().setVisibility(0);
            holder.m2350c().setDownloadProgress(this.f4204T);
            holder.m2350c().setContentDescription(TrackActionButton.m15877i(this.f4204T, holder.m2350c().getContext()));
        } else {
            holder.m2350c().setVisibility(8);
        }
        if (mediaEntity.getContentType() != 1) {
            holder.m2356i().setVisibility(0);
        } else {
            holder.m2356i().setVisibility(0);
        }
        if (mediaEntity.getContentType() != 1) {
            holder.m2351d().setVisibility(0);
            holder.m2351d().setChecked(mo2381N());
        } else {
            holder.m2351d().setVisibility(0);
            holder.m2351d().setChecked(mo2381N());
        }
        view = holder.f4175n;
        if (view != null) {
            C19981l.m26531m("root");
            throw null;
        }
        layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        num = this.f4206V;
        if (num != null) {
            int iIntValue2 = num.intValue();
            marginLayoutParams.setMarginStart(iIntValue2);
            marginLayoutParams.setMarginEnd(iIntValue2);
        } else {
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
        }
        view.setLayoutParams(marginLayoutParams);
        holder.m2349b(imageAspectRatio, mo2380M());
    }

    /* JADX INFO: renamed from: K */
    public abstract boolean mo2378K();

    /* JADX INFO: renamed from: L */
    public abstract boolean mo2379L();

    /* JADX INFO: renamed from: M */
    public abstract boolean mo2380M();

    /* JADX INFO: renamed from: N */
    public abstract boolean mo2381N();
}
