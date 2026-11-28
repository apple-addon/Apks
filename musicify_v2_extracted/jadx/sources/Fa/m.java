package Fa;

import Gj.A;
import J3.C1334e;
import J3.C1344j;
import android.content.Context;
import android.text.Html;
import android.widget.TextView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.MLArtworkObserver;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AirTime;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.search.fragments.viewpager.F;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.J;
import com.apple.android.music.utils.i1;
import java.text.NumberFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p338q8.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends p054c8.h<c> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f4193H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f4194L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f4195M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f4196Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f4197T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f4198U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f4199V;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public MediaEntity f4200x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f4201y;

    /* JADX WARN: Code duplicated, block: B:100:0x027c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0282  */
    /* JADX WARN: Code duplicated, block: B:103:0x0287  */
    /* JADX WARN: Code duplicated, block: B:106:0x0290  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:147:0x030d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0313  */
    /* JADX WARN: Code duplicated, block: B:150:0x0319  */
    /* JADX WARN: Code duplicated, block: B:152:0x031f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0325  */
    /* JADX WARN: Code duplicated, block: B:155:0x032b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0331  */
    /* JADX WARN: Code duplicated, block: B:158:0x0337  */
    /* JADX WARN: Code duplicated, block: B:160:0x033f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0345  */
    /* JADX WARN: Code duplicated, block: B:163:0x034b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0351  */
    /* JADX WARN: Code duplicated, block: B:166:0x0357  */
    /* JADX WARN: Code duplicated, block: B:167:0x035c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0378  */
    /* JADX WARN: Code duplicated, block: B:177:0x037e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0383  */
    /* JADX WARN: Code duplicated, block: B:188:0x039f  */
    /* JADX WARN: Code duplicated, block: B:200:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:203:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:205:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:206:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:232:0x0460  */
    /* JADX WARN: Code duplicated, block: B:241:0x0497  */
    /* JADX WARN: Code duplicated, block: B:242:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:259:0x0549  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:41:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x014d  */
    /* JADX WARN: Code duplicated, block: B:45:0x016b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0199  */
    /* JADX WARN: Code duplicated, block: B:49:0x019c  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:69:0x0202  */
    /* JADX WARN: Code duplicated, block: B:71:0x0208  */
    /* JADX WARN: Code duplicated, block: B:72:0x020e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0216  */
    /* JADX WARN: Code duplicated, block: B:76:0x021c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0221  */
    /* JADX WARN: Code duplicated, block: B:80:0x022a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0230  */
    /* JADX WARN: Code duplicated, block: B:83:0x0235  */
    /* JADX WARN: Code duplicated, block: B:86:0x023c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0241  */
    /* JADX WARN: Code duplicated, block: B:89:0x024c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0252  */
    /* JADX WARN: Code duplicated, block: B:92:0x0258  */
    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void i(c holder) throws Exception {
        float imageAspectRatio;
        String imageUrl;
        Context context;
        Attributes attributes;
        Date startTime;
        String upperCase;
        Context context2;
        Integer numValueOf;
        Attributes attributes2;
        String handle;
        String strE;
        Attributes attributes3;
        Attributes attributes4;
        String streamingRadioSubType;
        Attributes attributes5;
        String artistName;
        Attributes attributes6;
        String stationProviderName;
        Attributes attributes7;
        Attributes attributes8;
        EditorialNotes editorialNotes;
        Attributes attributes9;
        String playlistType;
        Attributes attributes10;
        Attributes attributes11;
        String curatorSocialHandle;
        Attributes attributes12;
        String curatorName;
        Attributes attributes13;
        Attributes attributes14;
        Date releaseDate;
        int i10;
        Attributes attributes15;
        String artistName2;
        Attributes attributes16;
        int iH;
        Meta meta;
        List<Snippet> snippets;
        List<Snippet> list;
        String text;
        AirTime airTime;
        Artwork artwork;
        String bgColor;
        kotlin.jvm.internal.l.g(holder, "holder");
        super.i(holder);
        MediaEntity mediaEntity = this.f4200x;
        Attributes attributes17 = mediaEntity.getAttributes();
        if (attributes17 != null && (artwork = attributes17.getArtwork()) != null && (bgColor = artwork.getBgColor()) != null) {
            holder.g().setBackgroundColor(bgColor);
        }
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
                    delegatingCollectionItemView.getLiveImageUrls().observe(this, new MLArtworkObserver(holder.g(), delegatingCollectionItemView, p199j7.a.CONSTRAINED_WIDTH));
                    delegatingCollectionItemView.notifyInitialImageUrl();
                }
                context = holder.e().getContext();
                kotlin.jvm.internal.l.f(context, "getContext(...)");
                attributes = mediaEntity.getAttributes();
                if (attributes != null || (airTime = attributes.getAirTime()) == null) {
                    startTime = null;
                } else {
                    startTime = airTime.getStartTime();
                }
                if (startTime != null) {
                    upperCase = J.s(context, startTime, J.a.MONTH_DAY_YEAR, null).toUpperCase(Locale.ROOT);
                    kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                } else {
                    upperCase = null;
                }
                if (upperCase != null || upperCase.length() == 0) {
                    holder.e().setVisibility(8);
                } else {
                    CustomTextView customTextViewE = holder.e();
                    C4153i c4153i = C4153i.f51285a;
                    customTextViewE.setText(Html.fromHtml(upperCase, 0));
                    holder.e().setVisibility(0);
                }
                i1.s(holder.m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
                CustomTextView customTextViewM = holder.m();
                p144gc.d dVarD = p144gc.d.d();
                Context context3 = holder.m().getContext();
                dVarD.getClass();
                G0.s(customTextViewM, mediaEntity, !p144gc.d.c(context3));
                if (this.f4198U) {
                    holder.m().setTextColor((holder.m().getCurrentTextColor() & 16777215) | 2130706432);
                    holder.d().setEnabled(false);
                } else {
                    holder.d().setEnabled(true);
                }
                context2 = holder.l().getContext();
                kotlin.jvm.internal.l.f(context2, "getContext(...)");
                mediaEntity.getTitle();
                mediaEntity.getContentType();
                numValueOf = Integer.valueOf(mediaEntity.getContentType());
                if (numValueOf.intValue() != 6) {
                    strE = null;
                } else if (numValueOf.intValue() == 3) {
                    attributes14 = mediaEntity.getAttributes();
                    if (attributes14 != null) {
                        releaseDate = attributes14.getReleaseDate();
                    } else {
                        releaseDate = null;
                    }
                    if (releaseDate != null) {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(releaseDate);
                        i10 = calendar.get(1);
                    } else {
                        i10 = 0;
                    }
                    if (i10 == 0) {
                        attributes16 = mediaEntity.getAttributes();
                        if (attributes16 != null) {
                            strE = attributes16.getArtistName();
                        } else {
                            strE = null;
                        }
                    } else {
                        NumberFormat numberFormat = NumberFormat.getInstance(Locale.getDefault());
                        numberFormat.setGroupingUsed(false);
                        attributes15 = mediaEntity.getAttributes();
                        if (attributes15 != null) {
                            artistName2 = attributes15.getArtistName();
                        } else {
                            artistName2 = null;
                        }
                        strE = context2.getString(R.string.profile_featured_movie_subtitle, artistName2, numberFormat.format(Integer.valueOf(i10)).toString());
                    }
                } else if (numValueOf.intValue() == 1) {
                    attributes13 = mediaEntity.getAttributes();
                    if (attributes13 != null) {
                        strE = attributes13.getArtistName();
                    } else {
                        strE = null;
                    }
                } else if (numValueOf.intValue() == 4) {
                    attributes9 = mediaEntity.getAttributes();
                    if (attributes9 != null) {
                        playlistType = attributes9.getPlaylistType();
                    } else {
                        playlistType = null;
                    }
                    if (kotlin.jvm.internal.l.c(playlistType, "user-shared")) {
                        attributes11 = mediaEntity.getAttributes();
                        if (attributes11 != null) {
                            curatorSocialHandle = attributes11.getCuratorSocialHandle();
                        } else {
                            curatorSocialHandle = null;
                        }
                        attributes12 = mediaEntity.getAttributes();
                        if (attributes12 != null) {
                            curatorName = attributes12.getCuratorName();
                        } else {
                            curatorName = null;
                        }
                        strE = C1344j.e("@", curatorSocialHandle, "(", curatorName, ")");
                    } else {
                        attributes10 = mediaEntity.getAttributes();
                        if (attributes10 != null) {
                            strE = attributes10.getCuratorName();
                        } else {
                            strE = null;
                        }
                    }
                } else if (numValueOf.intValue() != 11 || numValueOf.intValue() == 12) {
                    strE = F.a.d(context2, mediaEntity);
                } else if (numValueOf.intValue() == 9) {
                    attributes4 = mediaEntity.getAttributes();
                    if (attributes4 != null) {
                        streamingRadioSubType = attributes4.getStreamingRadioSubType();
                    } else {
                        streamingRadioSubType = null;
                    }
                    if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                        attributes8 = mediaEntity.getAttributes();
                        if (attributes8 != null || (editorialNotes = attributes8.getEditorialNotes()) == null) {
                            strE = null;
                        } else {
                            strE = editorialNotes.getStandard();
                        }
                    } else {
                        attributes5 = mediaEntity.getAttributes();
                        if (attributes5 != null) {
                            artistName = attributes5.getArtistName();
                        } else {
                            artistName = null;
                        }
                        if (artistName != null || A.Q(artistName)) {
                            attributes6 = mediaEntity.getAttributes();
                            if (attributes6 != null) {
                                stationProviderName = attributes6.getStationProviderName();
                            } else {
                                stationProviderName = null;
                            }
                            if (stationProviderName != null || stationProviderName.length() == 0) {
                                attributes7 = mediaEntity.getAttributes();
                                if (attributes7 != null) {
                                    strE = attributes7.getArtistName();
                                } else {
                                    strE = null;
                                }
                            } else {
                                Attributes attributes18 = mediaEntity.getAttributes();
                                if (attributes18 != null) {
                                    strE = attributes18.getStationProviderName();
                                } else {
                                    strE = null;
                                }
                            }
                        } else {
                            Attributes attributes19 = mediaEntity.getAttributes();
                            String stationProviderName2 = attributes19 != null ? attributes19.getStationProviderName() : null;
                            if (stationProviderName2 == null || A.Q(stationProviderName2)) {
                                attributes6 = mediaEntity.getAttributes();
                                if (attributes6 != null) {
                                    stationProviderName = attributes6.getStationProviderName();
                                } else {
                                    stationProviderName = null;
                                }
                                if (stationProviderName != null) {
                                    attributes7 = mediaEntity.getAttributes();
                                    if (attributes7 != null) {
                                        strE = attributes7.getArtistName();
                                    } else {
                                        strE = null;
                                    }
                                } else {
                                    attributes7 = mediaEntity.getAttributes();
                                    if (attributes7 != null) {
                                        strE = attributes7.getArtistName();
                                    } else {
                                        strE = null;
                                    }
                                }
                            } else {
                                Attributes attributes20 = mediaEntity.getAttributes();
                                String artistName3 = attributes20 != null ? attributes20.getArtistName() : null;
                                Attributes attributes21 = mediaEntity.getAttributes();
                                strE = C1334e.a(artistName3, "/", attributes21 != null ? attributes21.getStationProviderName() : null);
                            }
                        }
                    }
                } else if (numValueOf.intValue() == 2) {
                    attributes3 = mediaEntity.getAttributes();
                    if (attributes3 != null) {
                        strE = attributes3.getArtistName();
                    } else {
                        strE = null;
                    }
                } else if (numValueOf.intValue() == 14) {
                    strE = F.a.l(context2, mediaEntity);
                } else if (numValueOf.intValue() == 33) {
                    strE = F.a.h(context2, mediaEntity);
                } else if (numValueOf.intValue() == 27) {
                    strE = F.a.e(context2, mediaEntity);
                } else if (numValueOf.intValue() == 30) {
                    strE = F.a.f(context2, mediaEntity);
                } else if (numValueOf.intValue() == 10 && numValueOf.intValue() != 15) {
                    if (numValueOf.intValue() == 37) {
                        attributes2 = mediaEntity.getAttributes();
                        if (attributes2 != null) {
                            handle = attributes2.getHandle();
                        } else {
                            handle = null;
                        }
                        if (handle == null && handle.length() != 0) {
                            Attributes attributes22 = mediaEntity.getAttributes();
                            strE = A.b.e("@", attributes22 != null ? attributes22.getHandle() : null);
                        }
                    } else if (numValueOf.intValue() != 7 && numValueOf.intValue() != 45) {
                        mediaEntity.getContentType();
                        mediaEntity.getTitle();
                    }
                    strE = null;
                } else {
                    strE = null;
                }
                if (strE != null || A.Q(strE)) {
                    holder.l().setVisibility(8);
                } else {
                    holder.l().setVisibility(0);
                    TextView textViewL = holder.l();
                    C4153i c4153i2 = C4153i.f51285a;
                    textViewL.setText(Html.fromHtml(strE, 0));
                }
                if (1 != mediaEntity.getContentType()) {
                    holder.k().setVisibility(8);
                } else {
                    meta = mediaEntity.getMeta();
                    if (meta != null) {
                        snippets = meta.getSnippets();
                    } else {
                        snippets = null;
                    }
                    list = snippets;
                    if (list != null || list.isEmpty()) {
                        holder.k().setVisibility(8);
                    } else {
                        Meta meta2 = mediaEntity.getMeta();
                        List<Snippet> snippets2 = meta2 != null ? meta2.getSnippets() : null;
                        List<Snippet> list2 = snippets2;
                        if (list2 == null || list2.isEmpty() || (text = snippets2.get(0).getText()) == null || A.Q(text)) {
                            holder.k().setVisibility(8);
                        } else {
                            holder.k().setVisibility(0);
                            CustomTextView customTextViewK = holder.k();
                            Context context4 = holder.k().getContext();
                            kotlin.jvm.internal.l.f(context4, "getContext(...)");
                            CharSequence charSequenceA = F.a.a(context4, snippets2.get(0).getText());
                            if (charSequenceA == null) {
                                charSequenceA = "";
                            }
                            customTextViewK.setText(charSequenceA);
                        }
                    }
                }
                if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) && !K()) {
                    holder.c().setVisibility(4);
                    holder.n().setVisibility(0);
                    com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
                    int i11 = this.f4193H;
                    aVar.getClass();
                    iH = com.apple.android.music.download.controller.a.h(i11);
                    if (iH != 0) {
                        TintableImageView tintableImageViewN = holder.n();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        tintableImageViewN.setImageDrawable(AppleMusicApplication.a.a().getDrawable(iH));
                        TintableImageView tintableImageViewN2 = holder.n();
                        L7.b bVar = L7.b.f11625a;
                        Context context5 = holder.n().getContext();
                        kotlin.jvm.internal.l.f(context5, "getContext(...)");
                        int i12 = this.f4193H;
                        bVar.getClass();
                        tintableImageViewN2.setContentDescription(L7.b.a(context5, i12));
                        L7.b.b(holder.n());
                    } else {
                        holder.n().setVisibility(4);
                    }
                } else {
                    holder.n().setVisibility(8);
                }
                if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) && K() && !this.f4198U) {
                    holder.d().setVisibility(0);
                    holder.d().setChecked(N());
                } else {
                    holder.d().setVisibility(8);
                }
                if (K() && this.f4193H == 2) {
                    holder.n().setVisibility(4);
                    holder.c().setVisibility(0);
                    holder.c().setDownloadProgress(this.f4196Q);
                    holder.c().setContentDescription(TrackActionButton.i(this.f4196Q, holder.c().getContext()));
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
            holder.g().setVisibility(8);
            holder.j().setVisibility(0);
            holder.j().setUserName(mediaEntity.getTitle());
        }
        imageAspectRatio = 1.0f;
        context = holder.e().getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        attributes = mediaEntity.getAttributes();
        if (attributes != null) {
            startTime = null;
        } else {
            startTime = null;
        }
        if (startTime != null) {
            upperCase = J.s(context, startTime, J.a.MONTH_DAY_YEAR, null).toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        if (upperCase != null) {
            holder.e().setVisibility(8);
        } else {
            holder.e().setVisibility(8);
        }
        i1.s(holder.m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
        CustomTextView customTextViewM2 = holder.m();
        p144gc.d dVarD2 = p144gc.d.d();
        Context context6 = holder.m().getContext();
        dVarD2.getClass();
        G0.s(customTextViewM2, mediaEntity, !p144gc.d.c(context6));
        if (this.f4198U) {
            holder.m().setTextColor((holder.m().getCurrentTextColor() & 16777215) | 2130706432);
            holder.d().setEnabled(false);
        } else {
            holder.d().setEnabled(true);
        }
        context2 = holder.l().getContext();
        kotlin.jvm.internal.l.f(context2, "getContext(...)");
        mediaEntity.getTitle();
        mediaEntity.getContentType();
        numValueOf = Integer.valueOf(mediaEntity.getContentType());
        if (numValueOf.intValue() != 6) {
            strE = null;
        } else if (numValueOf.intValue() == 3) {
            attributes14 = mediaEntity.getAttributes();
            if (attributes14 != null) {
                releaseDate = attributes14.getReleaseDate();
            } else {
                releaseDate = null;
            }
            if (releaseDate != null) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(releaseDate);
                i10 = calendar2.get(1);
            } else {
                i10 = 0;
            }
            if (i10 == 0) {
                attributes16 = mediaEntity.getAttributes();
                if (attributes16 != null) {
                    strE = attributes16.getArtistName();
                } else {
                    strE = null;
                }
            } else {
                NumberFormat numberFormat2 = NumberFormat.getInstance(Locale.getDefault());
                numberFormat2.setGroupingUsed(false);
                attributes15 = mediaEntity.getAttributes();
                if (attributes15 != null) {
                    artistName2 = attributes15.getArtistName();
                } else {
                    artistName2 = null;
                }
                strE = context2.getString(R.string.profile_featured_movie_subtitle, artistName2, numberFormat2.format(Integer.valueOf(i10)).toString());
            }
        } else if (numValueOf.intValue() == 1) {
            attributes13 = mediaEntity.getAttributes();
            if (attributes13 != null) {
                strE = attributes13.getArtistName();
            } else {
                strE = null;
            }
        } else if (numValueOf.intValue() == 4) {
            attributes9 = mediaEntity.getAttributes();
            if (attributes9 != null) {
                playlistType = attributes9.getPlaylistType();
            } else {
                playlistType = null;
            }
            if (kotlin.jvm.internal.l.c(playlistType, "user-shared")) {
                attributes11 = mediaEntity.getAttributes();
                if (attributes11 != null) {
                    curatorSocialHandle = attributes11.getCuratorSocialHandle();
                } else {
                    curatorSocialHandle = null;
                }
                attributes12 = mediaEntity.getAttributes();
                if (attributes12 != null) {
                    curatorName = attributes12.getCuratorName();
                } else {
                    curatorName = null;
                }
                strE = C1344j.e("@", curatorSocialHandle, "(", curatorName, ")");
            } else {
                attributes10 = mediaEntity.getAttributes();
                if (attributes10 != null) {
                    strE = attributes10.getCuratorName();
                } else {
                    strE = null;
                }
            }
        } else if (numValueOf.intValue() != 11) {
            strE = F.a.d(context2, mediaEntity);
        } else if (numValueOf.intValue() == 9) {
            attributes4 = mediaEntity.getAttributes();
            if (attributes4 != null) {
                streamingRadioSubType = attributes4.getStreamingRadioSubType();
            } else {
                streamingRadioSubType = null;
            }
            if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                attributes8 = mediaEntity.getAttributes();
                if (attributes8 != null) {
                    strE = null;
                } else {
                    strE = null;
                }
            } else {
                attributes5 = mediaEntity.getAttributes();
                if (attributes5 != null) {
                    artistName = attributes5.getArtistName();
                } else {
                    artistName = null;
                }
                if (artistName != null) {
                    attributes6 = mediaEntity.getAttributes();
                    if (attributes6 != null) {
                        stationProviderName = attributes6.getStationProviderName();
                    } else {
                        stationProviderName = null;
                    }
                    if (stationProviderName != null) {
                        attributes7 = mediaEntity.getAttributes();
                        if (attributes7 != null) {
                            strE = attributes7.getArtistName();
                        } else {
                            strE = null;
                        }
                    } else {
                        attributes7 = mediaEntity.getAttributes();
                        if (attributes7 != null) {
                            strE = attributes7.getArtistName();
                        } else {
                            strE = null;
                        }
                    }
                } else {
                    attributes6 = mediaEntity.getAttributes();
                    if (attributes6 != null) {
                        stationProviderName = attributes6.getStationProviderName();
                    } else {
                        stationProviderName = null;
                    }
                    if (stationProviderName != null) {
                        attributes7 = mediaEntity.getAttributes();
                        if (attributes7 != null) {
                            strE = attributes7.getArtistName();
                        } else {
                            strE = null;
                        }
                    } else {
                        attributes7 = mediaEntity.getAttributes();
                        if (attributes7 != null) {
                            strE = attributes7.getArtistName();
                        } else {
                            strE = null;
                        }
                    }
                }
            }
        } else if (numValueOf.intValue() == 2) {
            attributes3 = mediaEntity.getAttributes();
            if (attributes3 != null) {
                strE = attributes3.getArtistName();
            } else {
                strE = null;
            }
        } else if (numValueOf.intValue() == 14) {
            strE = F.a.l(context2, mediaEntity);
        } else if (numValueOf.intValue() == 33) {
            strE = F.a.h(context2, mediaEntity);
        } else if (numValueOf.intValue() == 27) {
            strE = F.a.e(context2, mediaEntity);
        } else if (numValueOf.intValue() == 30) {
            strE = F.a.f(context2, mediaEntity);
        } else if (numValueOf.intValue() == 10) {
            strE = null;
        } else {
            if (numValueOf.intValue() == 37) {
                attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null) {
                    handle = attributes2.getHandle();
                } else {
                    handle = null;
                }
                if (handle == null) {
                }
            } else if (numValueOf.intValue() != 7) {
                mediaEntity.getContentType();
                mediaEntity.getTitle();
            }
            strE = null;
        }
        if (strE != null) {
            holder.l().setVisibility(8);
        } else {
            holder.l().setVisibility(8);
        }
        if (1 != mediaEntity.getContentType()) {
            holder.k().setVisibility(8);
        } else {
            meta = mediaEntity.getMeta();
            if (meta != null) {
                snippets = meta.getSnippets();
            } else {
                snippets = null;
            }
            list = snippets;
            if (list != null) {
                holder.k().setVisibility(8);
            } else {
                holder.k().setVisibility(8);
            }
        }
        if (mediaEntity.getContentType() != 1) {
            holder.c().setVisibility(4);
            holder.n().setVisibility(0);
            com.apple.android.music.download.controller.a aVar2 = com.apple.android.music.download.controller.a.f43025a;
            int i13 = this.f4193H;
            aVar2.getClass();
            iH = com.apple.android.music.download.controller.a.h(i13);
            if (iH != 0) {
                TintableImageView tintableImageViewN3 = holder.n();
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                tintableImageViewN3.setImageDrawable(AppleMusicApplication.a.a().getDrawable(iH));
                TintableImageView tintableImageViewN4 = holder.n();
                L7.b bVar2 = L7.b.f11625a;
                Context context7 = holder.n().getContext();
                kotlin.jvm.internal.l.f(context7, "getContext(...)");
                int i14 = this.f4193H;
                bVar2.getClass();
                tintableImageViewN4.setContentDescription(L7.b.a(context7, i14));
                L7.b.b(holder.n());
            } else {
                holder.n().setVisibility(4);
            }
        } else {
            holder.c().setVisibility(4);
            holder.n().setVisibility(0);
            com.apple.android.music.download.controller.a aVar3 = com.apple.android.music.download.controller.a.f43025a;
            int i15 = this.f4193H;
            aVar3.getClass();
            iH = com.apple.android.music.download.controller.a.h(i15);
            if (iH != 0) {
                TintableImageView tintableImageViewN5 = holder.n();
                AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f37873Q;
                tintableImageViewN5.setImageDrawable(AppleMusicApplication.a.a().getDrawable(iH));
                TintableImageView tintableImageViewN6 = holder.n();
                L7.b bVar3 = L7.b.f11625a;
                Context context8 = holder.n().getContext();
                kotlin.jvm.internal.l.f(context8, "getContext(...)");
                int i16 = this.f4193H;
                bVar3.getClass();
                tintableImageViewN6.setContentDescription(L7.b.a(context8, i16));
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
}
