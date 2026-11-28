package Fa;

import Gj.A;
import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.common.MLArtworkObserver;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.search.fragments.viewpager.F;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.i1;
import p338q8.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends p054c8.h<c> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f4162H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f4163L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f4164M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f4165Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f4166T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f4167U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f4168V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f4169W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f4170X;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public MediaEntity f4171x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f4172y;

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
    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void i(c holder) {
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
        int iH;
        kotlin.jvm.internal.l.g(holder, "holder");
        super.i(holder);
        MediaEntity mediaEntity = this.f4171x;
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        if (L()) {
            holder.f().setVisibility(0);
        } else {
            holder.f().setVisibility(4);
        }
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
                CustomTextView customTextViewE = holder.e();
                str = this.f4169W;
                if (str != null) {
                    spannedFromHtml = Html.fromHtml(str, 0);
                } else {
                    spannedFromHtml = null;
                }
                customTextViewE.setText(spannedFromHtml);
                CustomTextView customTextViewE2 = holder.e();
                str2 = this.f4169W;
                if (str2 != null || A.Q(str2)) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
                customTextViewE2.setVisibility(i10);
                i1.s(holder.m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
                G0.s(holder.m(), mediaEntity, !((p262mb.b) Oc.c.h().f()).h(holder.m().getContext()));
                G0.u(holder.m(), this.f4164M);
                holder.d().setEnabled(!this.f4164M);
                text = holder.m().getText();
                if (text != null || text.length() == 0) {
                    holder.m().setVisibility(4);
                } else {
                    holder.m().setVisibility(0);
                }
                context = holder.l().getContext();
                kotlin.jvm.internal.l.f(context, "getContext(...)");
                mediaEntity.getTitle();
                mediaEntity.getContentType();
                numValueOf = Integer.valueOf(mediaEntity.getContentType());
                if (numValueOf.intValue() == 6) {
                    if (numValueOf.intValue() == 3) {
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
                        string2 = context.getString(R.string.topresult_category);
                        kotlin.jvm.internal.l.f(string2, "getString(...)");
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
                        holder.l().setVisibility(8);
                    } else {
                        TextView textViewL = holder.l();
                        C4153i c4153i = C4153i.f51285a;
                        textViewL.setText(Html.fromHtml(string, 0));
                        holder.l().setVisibility(0);
                    }
                    if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) && !K()) {
                        holder.c().setVisibility(4);
                        holder.n().setVisibility(0);
                        com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
                        int i11 = this.f4162H;
                        aVar.getClass();
                        iH = com.apple.android.music.download.controller.a.h(i11);
                        if (iH != 0) {
                            holder.n().setImageDrawable(holder.n().getContext().getDrawable(iH));
                            TintableImageView tintableImageViewN = holder.n();
                            L7.b bVar = L7.b.f11625a;
                            Context context2 = holder.n().getContext();
                            kotlin.jvm.internal.l.f(context2, "getContext(...)");
                            int i12 = this.f4162H;
                            bVar.getClass();
                            tintableImageViewN.setContentDescription(L7.b.a(context2, i12));
                            L7.b.b(holder.n());
                        } else {
                            holder.n().setVisibility(4);
                        }
                    } else {
                        holder.n().setVisibility(8);
                    }
                    if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) && K() && !this.f4164M) {
                        holder.d().setVisibility(0);
                        holder.d().setChecked(N());
                    } else {
                        holder.d().setVisibility(8);
                    }
                    if (K() && this.f4162H == 2 && this.f4166T > 0.0d) {
                        holder.n().setVisibility(4);
                        holder.c().setVisibility(0);
                        holder.c().setDownloadProgress(this.f4166T);
                        holder.c().setContentDescription(TrackActionButton.i(this.f4166T, holder.c().getContext()));
                    } else {
                        holder.c().setVisibility(8);
                    }
                    if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2 || mediaEntity.getContentType() == 30 || mediaEntity.getContentType() == 27 || mediaEntity.getContentType() == 14) && !K()) {
                        holder.i().setVisibility(0);
                    } else {
                        holder.i().setVisibility(8);
                    }
                    holder.b(imageAspectRatio, M());
                }
                string2 = context.getString(R.string.topresult_artist);
                kotlin.jvm.internal.l.f(string2, "getString(...)");
                string = string2;
                if (string != null) {
                    holder.l().setVisibility(8);
                } else {
                    holder.l().setVisibility(8);
                }
                if (mediaEntity.getContentType() != 1) {
                    holder.c().setVisibility(4);
                    holder.n().setVisibility(0);
                    com.apple.android.music.download.controller.a aVar2 = com.apple.android.music.download.controller.a.f43025a;
                    int i13 = this.f4162H;
                    aVar2.getClass();
                    iH = com.apple.android.music.download.controller.a.h(i13);
                    if (iH != 0) {
                        holder.n().setImageDrawable(holder.n().getContext().getDrawable(iH));
                        TintableImageView tintableImageViewN2 = holder.n();
                        L7.b bVar2 = L7.b.f11625a;
                        Context context3 = holder.n().getContext();
                        kotlin.jvm.internal.l.f(context3, "getContext(...)");
                        int i14 = this.f4162H;
                        bVar2.getClass();
                        tintableImageViewN2.setContentDescription(L7.b.a(context3, i14));
                        L7.b.b(holder.n());
                    } else {
                        holder.n().setVisibility(4);
                    }
                } else {
                    holder.c().setVisibility(4);
                    holder.n().setVisibility(0);
                    com.apple.android.music.download.controller.a aVar3 = com.apple.android.music.download.controller.a.f43025a;
                    int i15 = this.f4162H;
                    aVar3.getClass();
                    iH = com.apple.android.music.download.controller.a.h(i15);
                    if (iH != 0) {
                        holder.n().setImageDrawable(holder.n().getContext().getDrawable(iH));
                        TintableImageView tintableImageViewN3 = holder.n();
                        L7.b bVar3 = L7.b.f11625a;
                        Context context4 = holder.n().getContext();
                        kotlin.jvm.internal.l.f(context4, "getContext(...)");
                        int i16 = this.f4162H;
                        bVar3.getClass();
                        tintableImageViewN3.setContentDescription(L7.b.a(context4, i16));
                        L7.b.b(holder.n());
                    } else {
                        holder.n().setVisibility(4);
                    }
                }
                if (mediaEntity.getContentType() != 1) {
                    holder.d().setVisibility(0);
                    holder.d().setChecked(N());
                } else {
                    holder.d().setVisibility(0);
                    holder.d().setChecked(N());
                }
                if (K()) {
                    holder.c().setVisibility(8);
                } else {
                    holder.c().setVisibility(8);
                }
                if (mediaEntity.getContentType() != 1) {
                    holder.i().setVisibility(0);
                } else {
                    holder.i().setVisibility(0);
                }
                holder.b(imageAspectRatio, M());
            }
            holder.g().setVisibility(8);
            holder.j().setVisibility(0);
            holder.j().setUserName(mediaEntity.getTitle());
        }
        imageAspectRatio = 1.0f;
        CustomTextView customTextViewE3 = holder.e();
        str = this.f4169W;
        if (str != null) {
            spannedFromHtml = Html.fromHtml(str, 0);
        } else {
            spannedFromHtml = null;
        }
        customTextViewE3.setText(spannedFromHtml);
        CustomTextView customTextViewE4 = holder.e();
        str2 = this.f4169W;
        if (str2 != null) {
            i10 = 8;
        } else {
            i10 = 8;
        }
        customTextViewE4.setVisibility(i10);
        i1.s(holder.m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
        G0.s(holder.m(), mediaEntity, !((p262mb.b) Oc.c.h().f()).h(holder.m().getContext()));
        G0.u(holder.m(), this.f4164M);
        holder.d().setEnabled(!this.f4164M);
        text = holder.m().getText();
        if (text != null) {
            holder.m().setVisibility(4);
        } else {
            holder.m().setVisibility(4);
        }
        context = holder.l().getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        mediaEntity.getTitle();
        mediaEntity.getContentType();
        numValueOf = Integer.valueOf(mediaEntity.getContentType());
        if (numValueOf.intValue() == 6) {
            if (numValueOf.intValue() == 3) {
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
                string2 = context.getString(R.string.topresult_category);
                kotlin.jvm.internal.l.f(string2, "getString(...)");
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
                holder.l().setVisibility(8);
            } else {
                holder.l().setVisibility(8);
            }
            if (mediaEntity.getContentType() != 1) {
                holder.c().setVisibility(4);
                holder.n().setVisibility(0);
                com.apple.android.music.download.controller.a aVar4 = com.apple.android.music.download.controller.a.f43025a;
                int i17 = this.f4162H;
                aVar4.getClass();
                iH = com.apple.android.music.download.controller.a.h(i17);
                if (iH != 0) {
                    holder.n().setImageDrawable(holder.n().getContext().getDrawable(iH));
                    TintableImageView tintableImageViewN4 = holder.n();
                    L7.b bVar4 = L7.b.f11625a;
                    Context context5 = holder.n().getContext();
                    kotlin.jvm.internal.l.f(context5, "getContext(...)");
                    int i18 = this.f4162H;
                    bVar4.getClass();
                    tintableImageViewN4.setContentDescription(L7.b.a(context5, i18));
                    L7.b.b(holder.n());
                } else {
                    holder.n().setVisibility(4);
                }
            } else {
                holder.c().setVisibility(4);
                holder.n().setVisibility(0);
                com.apple.android.music.download.controller.a aVar5 = com.apple.android.music.download.controller.a.f43025a;
                int i19 = this.f4162H;
                aVar5.getClass();
                iH = com.apple.android.music.download.controller.a.h(i19);
                if (iH != 0) {
                    holder.n().setImageDrawable(holder.n().getContext().getDrawable(iH));
                    TintableImageView tintableImageViewN5 = holder.n();
                    L7.b bVar5 = L7.b.f11625a;
                    Context context6 = holder.n().getContext();
                    kotlin.jvm.internal.l.f(context6, "getContext(...)");
                    int i110 = this.f4162H;
                    bVar5.getClass();
                    tintableImageViewN5.setContentDescription(L7.b.a(context6, i110));
                    L7.b.b(holder.n());
                } else {
                    holder.n().setVisibility(4);
                }
            }
            if (mediaEntity.getContentType() != 1) {
                holder.d().setVisibility(0);
                holder.d().setChecked(N());
            } else {
                holder.d().setVisibility(0);
                holder.d().setChecked(N());
            }
            if (K()) {
                holder.c().setVisibility(8);
            } else {
                holder.c().setVisibility(8);
            }
            if (mediaEntity.getContentType() != 1) {
                holder.i().setVisibility(0);
            } else {
                holder.i().setVisibility(0);
            }
            holder.b(imageAspectRatio, M());
        }
        string2 = context.getString(R.string.topresult_artist);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        string = string2;
        if (string != null) {
            holder.l().setVisibility(8);
        } else {
            holder.l().setVisibility(8);
        }
        if (mediaEntity.getContentType() != 1) {
            holder.c().setVisibility(4);
            holder.n().setVisibility(0);
            com.apple.android.music.download.controller.a aVar6 = com.apple.android.music.download.controller.a.f43025a;
            int i111 = this.f4162H;
            aVar6.getClass();
            iH = com.apple.android.music.download.controller.a.h(i111);
            if (iH != 0) {
                holder.n().setImageDrawable(holder.n().getContext().getDrawable(iH));
                TintableImageView tintableImageViewN6 = holder.n();
                L7.b bVar6 = L7.b.f11625a;
                Context context7 = holder.n().getContext();
                kotlin.jvm.internal.l.f(context7, "getContext(...)");
                int i112 = this.f4162H;
                bVar6.getClass();
                tintableImageViewN6.setContentDescription(L7.b.a(context7, i112));
                L7.b.b(holder.n());
            } else {
                holder.n().setVisibility(4);
            }
        } else {
            holder.c().setVisibility(4);
            holder.n().setVisibility(0);
            com.apple.android.music.download.controller.a aVar7 = com.apple.android.music.download.controller.a.f43025a;
            int i113 = this.f4162H;
            aVar7.getClass();
            iH = com.apple.android.music.download.controller.a.h(i113);
            if (iH != 0) {
                holder.n().setImageDrawable(holder.n().getContext().getDrawable(iH));
                TintableImageView tintableImageViewN7 = holder.n();
                L7.b bVar7 = L7.b.f11625a;
                Context context8 = holder.n().getContext();
                kotlin.jvm.internal.l.f(context8, "getContext(...)");
                int i114 = this.f4162H;
                bVar7.getClass();
                tintableImageViewN7.setContentDescription(L7.b.a(context8, i114));
                L7.b.b(holder.n());
            } else {
                holder.n().setVisibility(4);
            }
        }
        if (mediaEntity.getContentType() != 1) {
            holder.d().setVisibility(0);
            holder.d().setChecked(N());
        } else {
            holder.d().setVisibility(0);
            holder.d().setChecked(N());
        }
        if (K()) {
            holder.c().setVisibility(8);
        } else {
            holder.c().setVisibility(8);
        }
        if (mediaEntity.getContentType() != 1) {
            holder.i().setVisibility(0);
        } else {
            holder.i().setVisibility(0);
        }
        holder.b(imageAspectRatio, M());
    }

    public abstract boolean K();

    public abstract boolean L();

    public abstract boolean M();

    public abstract boolean N();

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.search_list_a;
    }
}
