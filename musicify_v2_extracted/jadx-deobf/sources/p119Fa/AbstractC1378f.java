package p119Fa;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.common.MLArtworkObserver;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.search.fragments.viewpager.C14681F;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15566i1;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p240L7.C3479b;
import p306Oc.C4446c;
import p579c8.AbstractC10157h;
import p709j7.EnumC19326a;
import p766mb.C20602b;
import p829q8.C21972G0;

/* JADX INFO: renamed from: Fa.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1378f extends AbstractC10157h<C1375c> {

    /* JADX INFO: renamed from: H */
    public int f4179H;

    /* JADX INFO: renamed from: L */
    public boolean f4180L;

    /* JADX INFO: renamed from: M */
    public boolean f4181M;

    /* JADX INFO: renamed from: Q */
    public boolean f4182Q;

    /* JADX INFO: renamed from: T */
    public float f4183T;

    /* JADX INFO: renamed from: U */
    public String f4184U;

    /* JADX INFO: renamed from: V */
    public boolean f4185V;

    /* JADX INFO: renamed from: W */
    public String f4186W;

    /* JADX INFO: renamed from: X */
    public boolean f4187X;

    /* JADX INFO: renamed from: x */
    public MediaEntity f4188x;

    /* JADX INFO: renamed from: y */
    public String f4189y;

    /* JADX WARN: Code duplicated, block: B:101:0x0287  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:112:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:120:0x032b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0366  */
    /* JADX WARN: Code duplicated, block: B:128:0x0375  */
    /* JADX WARN: Code duplicated, block: B:136:0x038f  */
    /* JADX WARN: Code duplicated, block: B:22:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:37:0x0135  */
    /* JADX WARN: Code duplicated, block: B:40:0x0167  */
    /* JADX WARN: Code duplicated, block: B:42:0x0174  */
    /* JADX WARN: Code duplicated, block: B:44:0x017b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0181  */
    /* JADX WARN: Code duplicated, block: B:47:0x0187  */
    /* JADX WARN: Code duplicated, block: B:48:0x018d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0193  */
    /* JADX WARN: Code duplicated, block: B:51:0x0199  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:66:0x01db  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:77:0x020a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0213  */
    /* JADX WARN: Code duplicated, block: B:80:0x021b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0220  */
    /* JADX WARN: Code duplicated, block: B:83:0x0228  */
    /* JADX WARN: Code duplicated, block: B:84:0x022d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0234  */
    /* JADX WARN: Code duplicated, block: B:87:0x023c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0244  */
    /* JADX WARN: Code duplicated, block: B:90:0x024c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0255  */
    /* JADX WARN: Code duplicated, block: B:96:0x0272  */
    /* JADX WARN: Code duplicated, block: B:99:0x0281  */
    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(C1375c holder) {
        float imageAspectRatio;
        String imageUrl;
        String str;
        Spanned spannedFromHtml;
        String str2;
        int i10;
        CharSequence text;
        Context context;
        Integer numValueOf;
        String string;
        String string2;
        int iM16312h;
        C19981l.m26525g(holder, "holder");
        super.mo2334i(holder);
        MediaEntity mediaEntity = this.f4188x;
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        if (mo2370L()) {
            holder.m2353f().setVisibility(0);
        } else {
            holder.m2353f().setVisibility(4);
        }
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
                CustomTextView customTextViewM2352e = holder.m2352e();
                str = this.f4186W;
                if (str != null) {
                    spannedFromHtml = Html.fromHtml(str, 0);
                } else {
                    spannedFromHtml = null;
                }
                customTextViewM2352e.setText(spannedFromHtml);
                CustomTextView customTextViewM2352e2 = holder.m2352e();
                str2 = this.f4186W;
                if (str2 != null || C1708A.m2860Q(str2)) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
                customTextViewM2352e2.setVisibility(i10);
                C15566i1.m19451s(holder.m2360m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
                C21972G0.m28628s(holder.m2360m(), mediaEntity, !((C20602b) C4446c.m6770h().m26781f()).mo27165h(holder.m2360m().getContext()));
                C21972G0.m28630u(holder.m2360m(), this.f4181M);
                holder.m2351d().setEnabled(!this.f4181M);
                text = holder.m2360m().getText();
                if (text != null || text.length() == 0) {
                    holder.m2360m().setVisibility(4);
                } else {
                    holder.m2360m().setVisibility(0);
                }
                context = holder.m2359l().getContext();
                C19981l.m26524f(context, "getContext(...)");
                mediaEntity.getTitle();
                mediaEntity.getContentType();
                numValueOf = Integer.valueOf(mediaEntity.getContentType());
                if (numValueOf.intValue() == 6) {
                    if (numValueOf.intValue() == 3) {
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
                        string2 = context.getString(R.string.topresult_category);
                        C19981l.m26524f(string2, "getString(...)");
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
                        holder.m2359l().setVisibility(8);
                    } else {
                        TextView textViewM2359l = holder.m2359l();
                        C15564i c15564i = C15564i.f52666a;
                        textViewM2359l.setText(Html.fromHtml(string, 0));
                        holder.m2359l().setVisibility(0);
                    }
                    if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) && !mo2369K()) {
                        holder.m2350c().setVisibility(4);
                        holder.m2361n().setVisibility(0);
                        C12357a c12357a = C12357a.f44236a;
                        int i11 = this.f4179H;
                        c12357a.getClass();
                        iM16312h = C12357a.m16312h(i11);
                        if (iM16312h != 0) {
                            holder.m2361n().setImageDrawable(holder.m2361n().getContext().getDrawable(iM16312h));
                            TintableImageView tintableImageViewM2361n = holder.m2361n();
                            C3479b c3479b = C3479b.f11759a;
                            Context context2 = holder.m2361n().getContext();
                            C19981l.m26524f(context2, "getContext(...)");
                            int i12 = this.f4179H;
                            c3479b.getClass();
                            tintableImageViewM2361n.setContentDescription(C3479b.m5405a(context2, i12));
                            C3479b.m5406b(holder.m2361n());
                        } else {
                            holder.m2361n().setVisibility(4);
                        }
                    } else {
                        holder.m2361n().setVisibility(8);
                    }
                    if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) && mo2369K() && !this.f4181M) {
                        holder.m2351d().setVisibility(0);
                        holder.m2351d().setChecked(mo2372N());
                    } else {
                        holder.m2351d().setVisibility(8);
                    }
                    if (mo2369K() && this.f4179H == 2 && this.f4183T > 0.0d) {
                        holder.m2361n().setVisibility(4);
                        holder.m2350c().setVisibility(0);
                        holder.m2350c().setDownloadProgress(this.f4183T);
                        holder.m2350c().setContentDescription(TrackActionButton.m15877i(this.f4183T, holder.m2350c().getContext()));
                    } else {
                        holder.m2350c().setVisibility(8);
                    }
                    if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2 || mediaEntity.getContentType() == 30 || mediaEntity.getContentType() == 27 || mediaEntity.getContentType() == 14) && !mo2369K()) {
                        holder.m2356i().setVisibility(0);
                    } else {
                        holder.m2356i().setVisibility(8);
                    }
                    holder.m2349b(imageAspectRatio, mo2371M());
                }
                string2 = context.getString(R.string.topresult_artist);
                C19981l.m26524f(string2, "getString(...)");
                string = string2;
                if (string != null) {
                    holder.m2359l().setVisibility(8);
                } else {
                    holder.m2359l().setVisibility(8);
                }
                if (mediaEntity.getContentType() != 1) {
                    holder.m2350c().setVisibility(4);
                    holder.m2361n().setVisibility(0);
                    C12357a c12357a2 = C12357a.f44236a;
                    int i13 = this.f4179H;
                    c12357a2.getClass();
                    iM16312h = C12357a.m16312h(i13);
                    if (iM16312h != 0) {
                        holder.m2361n().setImageDrawable(holder.m2361n().getContext().getDrawable(iM16312h));
                        TintableImageView tintableImageViewM2361n2 = holder.m2361n();
                        C3479b c3479b2 = C3479b.f11759a;
                        Context context3 = holder.m2361n().getContext();
                        C19981l.m26524f(context3, "getContext(...)");
                        int i14 = this.f4179H;
                        c3479b2.getClass();
                        tintableImageViewM2361n2.setContentDescription(C3479b.m5405a(context3, i14));
                        C3479b.m5406b(holder.m2361n());
                    } else {
                        holder.m2361n().setVisibility(4);
                    }
                } else {
                    holder.m2350c().setVisibility(4);
                    holder.m2361n().setVisibility(0);
                    C12357a c12357a3 = C12357a.f44236a;
                    int i15 = this.f4179H;
                    c12357a3.getClass();
                    iM16312h = C12357a.m16312h(i15);
                    if (iM16312h != 0) {
                        holder.m2361n().setImageDrawable(holder.m2361n().getContext().getDrawable(iM16312h));
                        TintableImageView tintableImageViewM2361n3 = holder.m2361n();
                        C3479b c3479b3 = C3479b.f11759a;
                        Context context4 = holder.m2361n().getContext();
                        C19981l.m26524f(context4, "getContext(...)");
                        int i16 = this.f4179H;
                        c3479b3.getClass();
                        tintableImageViewM2361n3.setContentDescription(C3479b.m5405a(context4, i16));
                        C3479b.m5406b(holder.m2361n());
                    } else {
                        holder.m2361n().setVisibility(4);
                    }
                }
                if (mediaEntity.getContentType() != 1) {
                    holder.m2351d().setVisibility(0);
                    holder.m2351d().setChecked(mo2372N());
                } else {
                    holder.m2351d().setVisibility(0);
                    holder.m2351d().setChecked(mo2372N());
                }
                if (mo2369K()) {
                    holder.m2350c().setVisibility(8);
                } else {
                    holder.m2350c().setVisibility(8);
                }
                if (mediaEntity.getContentType() != 1) {
                    holder.m2356i().setVisibility(0);
                } else {
                    holder.m2356i().setVisibility(0);
                }
                holder.m2349b(imageAspectRatio, mo2371M());
            }
            holder.m2354g().setVisibility(8);
            holder.m2357j().setVisibility(0);
            holder.m2357j().setUserName(mediaEntity.getTitle());
        }
        imageAspectRatio = 1.0f;
        CustomTextView customTextViewM2352e3 = holder.m2352e();
        str = this.f4186W;
        if (str != null) {
            spannedFromHtml = Html.fromHtml(str, 0);
        } else {
            spannedFromHtml = null;
        }
        customTextViewM2352e3.setText(spannedFromHtml);
        CustomTextView customTextViewM2352e4 = holder.m2352e();
        str2 = this.f4186W;
        if (str2 != null) {
            i10 = 8;
        } else {
            i10 = 8;
        }
        customTextViewM2352e4.setVisibility(i10);
        C15566i1.m19451s(holder.m2360m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
        C21972G0.m28628s(holder.m2360m(), mediaEntity, !((C20602b) C4446c.m6770h().m26781f()).mo27165h(holder.m2360m().getContext()));
        C21972G0.m28630u(holder.m2360m(), this.f4181M);
        holder.m2351d().setEnabled(!this.f4181M);
        text = holder.m2360m().getText();
        if (text != null) {
            holder.m2360m().setVisibility(4);
        } else {
            holder.m2360m().setVisibility(4);
        }
        context = holder.m2359l().getContext();
        C19981l.m26524f(context, "getContext(...)");
        mediaEntity.getTitle();
        mediaEntity.getContentType();
        numValueOf = Integer.valueOf(mediaEntity.getContentType());
        if (numValueOf.intValue() == 6) {
            if (numValueOf.intValue() == 3) {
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
                string2 = context.getString(R.string.topresult_category);
                C19981l.m26524f(string2, "getString(...)");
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
                holder.m2359l().setVisibility(8);
            } else {
                holder.m2359l().setVisibility(8);
            }
            if (mediaEntity.getContentType() != 1) {
                holder.m2350c().setVisibility(4);
                holder.m2361n().setVisibility(0);
                C12357a c12357a4 = C12357a.f44236a;
                int i17 = this.f4179H;
                c12357a4.getClass();
                iM16312h = C12357a.m16312h(i17);
                if (iM16312h != 0) {
                    holder.m2361n().setImageDrawable(holder.m2361n().getContext().getDrawable(iM16312h));
                    TintableImageView tintableImageViewM2361n4 = holder.m2361n();
                    C3479b c3479b4 = C3479b.f11759a;
                    Context context5 = holder.m2361n().getContext();
                    C19981l.m26524f(context5, "getContext(...)");
                    int i18 = this.f4179H;
                    c3479b4.getClass();
                    tintableImageViewM2361n4.setContentDescription(C3479b.m5405a(context5, i18));
                    C3479b.m5406b(holder.m2361n());
                } else {
                    holder.m2361n().setVisibility(4);
                }
            } else {
                holder.m2350c().setVisibility(4);
                holder.m2361n().setVisibility(0);
                C12357a c12357a5 = C12357a.f44236a;
                int i19 = this.f4179H;
                c12357a5.getClass();
                iM16312h = C12357a.m16312h(i19);
                if (iM16312h != 0) {
                    holder.m2361n().setImageDrawable(holder.m2361n().getContext().getDrawable(iM16312h));
                    TintableImageView tintableImageViewM2361n5 = holder.m2361n();
                    C3479b c3479b5 = C3479b.f11759a;
                    Context context6 = holder.m2361n().getContext();
                    C19981l.m26524f(context6, "getContext(...)");
                    int i110 = this.f4179H;
                    c3479b5.getClass();
                    tintableImageViewM2361n5.setContentDescription(C3479b.m5405a(context6, i110));
                    C3479b.m5406b(holder.m2361n());
                } else {
                    holder.m2361n().setVisibility(4);
                }
            }
            if (mediaEntity.getContentType() != 1) {
                holder.m2351d().setVisibility(0);
                holder.m2351d().setChecked(mo2372N());
            } else {
                holder.m2351d().setVisibility(0);
                holder.m2351d().setChecked(mo2372N());
            }
            if (mo2369K()) {
                holder.m2350c().setVisibility(8);
            } else {
                holder.m2350c().setVisibility(8);
            }
            if (mediaEntity.getContentType() != 1) {
                holder.m2356i().setVisibility(0);
            } else {
                holder.m2356i().setVisibility(0);
            }
            holder.m2349b(imageAspectRatio, mo2371M());
        }
        string2 = context.getString(R.string.topresult_artist);
        C19981l.m26524f(string2, "getString(...)");
        string = string2;
        if (string != null) {
            holder.m2359l().setVisibility(8);
        } else {
            holder.m2359l().setVisibility(8);
        }
        if (mediaEntity.getContentType() != 1) {
            holder.m2350c().setVisibility(4);
            holder.m2361n().setVisibility(0);
            C12357a c12357a6 = C12357a.f44236a;
            int i111 = this.f4179H;
            c12357a6.getClass();
            iM16312h = C12357a.m16312h(i111);
            if (iM16312h != 0) {
                holder.m2361n().setImageDrawable(holder.m2361n().getContext().getDrawable(iM16312h));
                TintableImageView tintableImageViewM2361n6 = holder.m2361n();
                C3479b c3479b6 = C3479b.f11759a;
                Context context7 = holder.m2361n().getContext();
                C19981l.m26524f(context7, "getContext(...)");
                int i112 = this.f4179H;
                c3479b6.getClass();
                tintableImageViewM2361n6.setContentDescription(C3479b.m5405a(context7, i112));
                C3479b.m5406b(holder.m2361n());
            } else {
                holder.m2361n().setVisibility(4);
            }
        } else {
            holder.m2350c().setVisibility(4);
            holder.m2361n().setVisibility(0);
            C12357a c12357a7 = C12357a.f44236a;
            int i113 = this.f4179H;
            c12357a7.getClass();
            iM16312h = C12357a.m16312h(i113);
            if (iM16312h != 0) {
                holder.m2361n().setImageDrawable(holder.m2361n().getContext().getDrawable(iM16312h));
                TintableImageView tintableImageViewM2361n7 = holder.m2361n();
                C3479b c3479b7 = C3479b.f11759a;
                Context context8 = holder.m2361n().getContext();
                C19981l.m26524f(context8, "getContext(...)");
                int i114 = this.f4179H;
                c3479b7.getClass();
                tintableImageViewM2361n7.setContentDescription(C3479b.m5405a(context8, i114));
                C3479b.m5406b(holder.m2361n());
            } else {
                holder.m2361n().setVisibility(4);
            }
        }
        if (mediaEntity.getContentType() != 1) {
            holder.m2351d().setVisibility(0);
            holder.m2351d().setChecked(mo2372N());
        } else {
            holder.m2351d().setVisibility(0);
            holder.m2351d().setChecked(mo2372N());
        }
        if (mo2369K()) {
            holder.m2350c().setVisibility(8);
        } else {
            holder.m2350c().setVisibility(8);
        }
        if (mediaEntity.getContentType() != 1) {
            holder.m2356i().setVisibility(0);
        } else {
            holder.m2356i().setVisibility(0);
        }
        holder.m2349b(imageAspectRatio, mo2371M());
    }

    /* JADX INFO: renamed from: K */
    public abstract boolean mo2369K();

    /* JADX INFO: renamed from: L */
    public abstract boolean mo2370L();

    /* JADX INFO: renamed from: M */
    public abstract boolean mo2371M();

    /* JADX INFO: renamed from: N */
    public abstract boolean mo2372N();

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.search_list_a;
    }
}
